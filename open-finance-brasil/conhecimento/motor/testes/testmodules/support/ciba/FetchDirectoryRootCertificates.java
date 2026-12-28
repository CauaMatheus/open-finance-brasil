package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.nimbusds.jose.util.X509CertUtils;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.extensions.DirectoryRootsService;
import net.openid.conformance.extensions.DirectoryRootsUnavailableException;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.testmodule.Environment;

import java.security.cert.X509Certificate;
import java.util.List;

/**
 * Kept apart from the certificate checks so the notification endpoint can tell the Directory being
 * unreachable, which is a fault on the Conformance Suite's side, from the holder presenting a bad certificate.
 */
public class FetchDirectoryRootCertificates extends AbstractCondition {

	public static final String ROOTS_ENV_KEY = "directory_root_certificates";
	public static final String CERTIFICATES_KEY = "certificates";

	@Override
	@PostEnvironment(required = ROOTS_ENV_KEY)
	public Environment evaluate(Environment env) {
		List<X509Certificate> roots;
		try {
			roots = getDirectoryRootsService().getRootCertificates();
		} catch (DirectoryRootsUnavailableException e) {
			throw error("The certificate roots published by the Directory could not be obtained, so the client "
				+ "certificate presented with the ping notification could not be validated. This is a fault on the "
				+ "Conformance Suite's side, not a finding against the holder.", e);
		}
		if (roots.isEmpty()) {
			throw error("The Directory published no certificate roots, so the client certificate presented with "
				+ "the ping notification could not be validated. This is a fault on the Conformance Suite's side, "
				+ "not a finding against the holder.");
		}

		JsonArray certificates = new JsonArray();
		for (X509Certificate root : roots) {
			certificates.add(X509CertUtils.toPEMString(root));
		}
		JsonObject published = new JsonObject();
		published.add(CERTIFICATES_KEY, certificates);
		env.putObject(ROOTS_ENV_KEY, published);

		logSuccess("Obtained the certificate roots published by the Directory", args("roots", roots.size()));

		return env;
	}

	protected DirectoryRootsService getDirectoryRootsService() {
		return SpringContext.getBean(DirectoryRootsService.class);
	}
}
