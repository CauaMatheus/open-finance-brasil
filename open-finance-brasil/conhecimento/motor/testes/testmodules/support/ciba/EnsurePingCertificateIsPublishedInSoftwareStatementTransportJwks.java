package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.nimbusds.jose.util.X509CertUtils;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Base64;
import java.util.Optional;

public class EnsurePingCertificateIsPublishedInSoftwareStatementTransportJwks extends AbstractPingCertificateCondition {

	public static final String PUBLISHED_CERTIFICATE_ENV_KEY = "ciba_ping_certificate_published_thumbprint";

	@Override
	@PreEnvironment(required = {FetchSoftwareStatementTransportJwksFromDirectory.TRANSPORT_JWKS_ENV_KEY,
		ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY},
		strings = EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY)
	@PostEnvironment(strings = PUBLISHED_CERTIFICATE_ENV_KEY)
	public Environment evaluate(Environment env) {
		X509Certificate leaf = presentedCertificates(
			env.getString(EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY)).get(0);
		JsonArray keys = env.getObject(FetchSoftwareStatementTransportJwksFromDirectory.TRANSPORT_JWKS_ENV_KEY)
			.getAsJsonArray("keys");
		String softwareId = env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY,
			ExtractCibaPingCertificateSubject.SOFTWARE_ID_SUBJECT_KEY);

		JsonObject published = publishedKeyFor(leaf, keys).orElseThrow(() -> error("The certificate the holder "
				+ "presented on the ping notification is not published in the transport keys of its software "
				+ "statement in the Directory. The holder must deliver pings with a transport certificate "
				+ "registered for that software statement.",
			args("software_statement_id", softwareId,
				"subjectdn", leaf.getSubjectX500Principal().getName(),
				"published_keys", keys.size())));

		String thumbprint = X509CertUtils.computeSHA256Thumbprint(leaf).toString();
		env.putString(PUBLISHED_CERTIFICATE_ENV_KEY, thumbprint);

		logSuccess("The certificate the holder presented on the ping notification is published in the transport "
				+ "keys of its software statement in the Directory",
			args("software_statement_id", softwareId,
				"kid", published.get("kid"),
				"x5t#S256", thumbprint));

		return env;
	}

	private Optional<JsonObject> publishedKeyFor(X509Certificate leaf, JsonArray keys) {
		byte[] presented;
		try {
			presented = leaf.getEncoded();
		} catch (CertificateEncodingException e) {
			throw error("The certificate the holder presented on the ping notification could not be encoded.", e);
		}

		for (JsonElement key : keys) {
			if (!key.isJsonObject()) {
				continue;
			}
			JsonObject candidate = key.getAsJsonObject();
			if (firstX5c(candidate).filter(published -> Arrays.equals(presented, published)).isPresent()) {
				return Optional.of(candidate);
			}
		}
		return Optional.empty();
	}

	private Optional<byte[]> firstX5c(JsonObject key) {
		JsonElement x5c = key.get("x5c");
		if (x5c == null || !x5c.isJsonArray() || x5c.getAsJsonArray().isEmpty()
				|| !x5c.getAsJsonArray().get(0).isJsonPrimitive()
				|| !x5c.getAsJsonArray().get(0).getAsJsonPrimitive().isString()) {
			return Optional.empty();
		}
		try {
			return Optional.of(Base64.getDecoder().decode(OIDFJSON.getString(x5c.getAsJsonArray().get(0))));
		} catch (IllegalArgumentException e) {
			log("Skipped a key in the transport keys of the software statement because its first x5c entry is not "
					+ "valid base64",
				args("kid", key.get("kid"), "error", e.getMessage()));
			return Optional.empty();
		}
	}
}
