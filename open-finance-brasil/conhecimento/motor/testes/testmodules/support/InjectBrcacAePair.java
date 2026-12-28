package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.util.PEMFormatter;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.dcr.CertificateUtils;
import net.openid.conformance.extensions.yacs.dcr.DirectoryCredentialResolver;
import net.openid.conformance.extensions.yacs.dcr.DirectoryCredentials;
import net.openid.conformance.extensions.yacs.dcr.KmsDirectoryCredentials;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/**
 * Loads the BRCAC pair of one certification authority into mtls2 (BRCAC in force), mtls3 (AE BRCAC),
 * directory2.client_id and client.jwks. Where the tool holds directory credentials (YACS) the pair comes from
 * the named KMS credential sets brcac-ae-[key]-current and brcac-ae-[key]-ae; elsewhere from the config block brcac_ae.[key].
 */
public class InjectBrcacAePair extends AbstractCondition {

	private record BrcacPair(JsonObject mtls2, JsonObject mtls3, String directoryClientId, JsonObject jwks,
							 X509Certificate currentCert, X509Certificate aeCert, String source) {
	}

	@Override
	@PreEnvironment(required = "config", strings = {"brcac_ae_certification_authority", "brcac_ae_key"})
	public Environment evaluate(Environment env) {
		String certificationAuthority = env.getString("brcac_ae_certification_authority");
		String key = env.getString("brcac_ae_key");

		BrcacPair pair;
		try {
			DirectoryCredentialResolver resolver = SpringContext.getBean(DirectoryCredentialResolver.class);
			pair = loadFromCredentialSets(resolver, certificationAuthority, key);
		} catch (NoSuchBeanDefinitionException e) {
			pair = loadFromConfig(env, certificationAuthority, key);
		}

		if (pair.currentCert().equals(pair.aeCert())) {
			throw error(toolProblem(String.format("The two certificates of the %s BRCAC pair are the same certificate", certificationAuthority)),
				args("certification_authority", certificationAuthority, "certificate", describe(pair.currentCert())));
		}

		JsonObject currentSubject = subject(certificationAuthority, pair.currentCert());
		JsonObject aeSubject = subject(certificationAuthority, pair.aeCert());
		String currentOrgId = OIDFJSON.getString(currentSubject.get("ou"));
		String aeOrgId = OIDFJSON.getString(aeSubject.get("ou"));
		String currentSoftwareStatementId = OIDFJSON.getString(currentSubject.get("brazil_software_id"));
		String aeSoftwareStatementId = OIDFJSON.getString(aeSubject.get("brazil_software_id"));
		if (!currentOrgId.equals(aeOrgId) || !currentSoftwareStatementId.equals(aeSoftwareStatementId)) {
			throw error(toolProblem(String.format("The two certificates of the %s BRCAC pair are not issued for the same organisation and Software Statement", certificationAuthority)),
				args("certification_authority", certificationAuthority,
					"current_org_id", currentOrgId,
					"ae_org_id", aeOrgId,
					"current_software_statement_id", currentSoftwareStatementId,
					"ae_software_statement_id", aeSoftwareStatementId));
		}

		writePair(env, pair);

		logSuccess(String.format("Loaded the BRCAC pair for %s from %s", certificationAuthority, pair.source()),
			args("certification_authority", certificationAuthority,
				"org_id", aeOrgId,
				"software_statement_id", aeSoftwareStatementId,
				"current_brcac", describe(pair.currentCert()),
				"ae_brcac", describe(pair.aeCert())));
		return env;
	}

	private BrcacPair loadFromCredentialSets(DirectoryCredentialResolver resolver, String certificationAuthority, String key) {
		String currentCredentialSet = DirectoryCredentialResolver.brcacAeProfileName(key, false);
		String aeCredentialSet = DirectoryCredentialResolver.brcacAeProfileName(key, true);

		DirectoryCredentials current;
		DirectoryCredentials ae;
		X509Certificate currentCert;
		X509Certificate aeCert;
		try {
			current = resolver.brcacAeCredentials(key, false);
			ae = resolver.brcacAeCredentials(key, true);
			currentCert = current.clientCert();
			aeCert = ae.clientCert();
		} catch (RuntimeException e) {
			throw error(notConfigured(certificationAuthority), e, args("certification_authority", certificationAuthority,
				"credential_sets", currentCredentialSet + ", " + aeCredentialSet));
		}

		if (!(current instanceof KmsDirectoryCredentials) || !(ae instanceof KmsDirectoryCredentials)) {
			throw error(toolProblem(String.format("The BRCAC pair for %s must be held in KMS, so that no key material reaches the test configuration or the test log", certificationAuthority)),
				args("certification_authority", certificationAuthority));
		}

		JsonObject mtls2 = new JsonObject();
		current.populateMtlsConfig(mtls2);
		JsonObject mtls3 = new JsonObject();
		ae.populateMtlsConfig(mtls3);

		String directoryClientId = Strings.isNullOrEmpty(current.directoryClientId()) ? ae.directoryClientId() : current.directoryClientId();
		return new BrcacPair(mtls2, mtls3, directoryClientId, ae.signingJwks(), currentCert, aeCert, "the tool's credential sets");
	}

	private BrcacPair loadFromConfig(Environment env, String certificationAuthority, String key) {
		String block = "brcac_ae." + key;
		List<String> required = List.of("current.cert", "current.key", "ae.cert", "ae.key", "directory_client_id", "jwks");

		List<String> missing = new ArrayList<>();
		for (String path : required) {
			JsonElement element = env.getElementFromObject("config", block + "." + path);
			if (element == null || element.isJsonNull() || (element.isJsonPrimitive() && Strings.isNullOrEmpty(OIDFJSON.getString(element)))) {
				missing.add(block + "." + path);
			}
		}
		if (!missing.isEmpty()) {
			throw error(notConfigured(certificationAuthority), args("certification_authority", certificationAuthority, "missing", missing));
		}

		JsonObject current = env.getElementFromObject("config", block + ".current").getAsJsonObject().deepCopy();
		JsonObject ae = env.getElementFromObject("config", block + ".ae").getAsJsonObject().deepCopy();
		String directoryClientId = env.getString("config", block + ".directory_client_id");
		JsonElement jwks = env.getElementFromObject("config", block + ".jwks");
		if (!jwks.isJsonObject()) {
			throw error(notConfigured(certificationAuthority), args("certification_authority", certificationAuthority, "invalid", block + ".jwks"));
		}

		X509Certificate currentCert;
		X509Certificate aeCert;
		try {
			currentCert = parseCertificate(OIDFJSON.getString(current.get("cert")));
			aeCert = parseCertificate(OIDFJSON.getString(ae.get("cert")));
		} catch (CertificateException | IllegalArgumentException e) {
			throw error(notConfigured(certificationAuthority), e, args("certification_authority", certificationAuthority));
		}

		return new BrcacPair(current, ae, directoryClientId, jwks.getAsJsonObject().deepCopy(), currentCert, aeCert, "the test configuration");
	}

	private void writePair(Environment env, BrcacPair pair) {
		JsonObject config = env.getObject("config");
		config.add("mtls2", pair.mtls2());
		config.add("mtls3", pair.mtls3());

		JsonObject directory2 = new JsonObject();
		directory2.addProperty("client_id", pair.directoryClientId());
		config.add("directory2", directory2);

		JsonObject client = config.has("client") ? config.getAsJsonObject("client") : new JsonObject();
		client.add("jwks", pair.jwks());
		client.add("org_jwks", pair.jwks());
		config.add("client", client);

		env.putObject("config", config);
	}

	private X509Certificate parseCertificate(String pem) throws CertificateException {
		return CertificateUtils.generateCertificateFromDER(Base64.getDecoder().decode(PEMFormatter.stripPEM(pem)));
	}

	private JsonObject subject(String certificationAuthority, X509Certificate cert) {
		try {
			return CertificateUtils.extractSubject(cert);
		} catch (RuntimeException e) {
			throw error(toolProblem(String.format("A certificate of the %s BRCAC pair does not identify its organisation and Software Statement", certificationAuthority)),
				e, args("certification_authority", certificationAuthority, "subject", cert.getSubjectX500Principal().getName()));
		}
	}

	private String notConfigured(String certificationAuthority) {
		return toolProblem(String.format("The BRCAC pair for %s is not configured on this tool", certificationAuthority));
	}

	private String toolProblem(String message) {
		return message + ". This is a problem with the test tool's configuration, not a failure of the institution under test";
	}

	private Map<String, String> describe(X509Certificate cert) {
		return Map.of(
			"subject", cert.getSubjectX500Principal().getName(),
			"issuer", cert.getIssuerX500Principal().getName(),
			"not_after", cert.getNotAfter().toInstant().toString());
	}
}
