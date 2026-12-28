package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import com.nimbusds.jose.util.X509CertUtils;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.security.GeneralSecurityException;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertStore;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The mutual-TLS edge in front of the notification endpoint accepts any certificate the holder can prove
 * possession of, so whether that certificate is currently valid and was issued under the Directory's
 * trust roots is decided here.
 */
public class EnsurePingCertificateIsTrustedByDirectory extends AbstractPingCertificateCondition {

	public static final String TRUST_ANCHOR_ENV_KEY = "ciba_ping_certificate_trust_anchor";

	@Override
	@PreEnvironment(required = FetchDirectoryRootCertificates.ROOTS_ENV_KEY,
		strings = EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY)
	@PostEnvironment(strings = TRUST_ANCHOR_ENV_KEY)
	public Environment evaluate(Environment env) {
		List<X509Certificate> presented = presentedCertificates(
			env.getString(EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY));
		X509Certificate leaf = presented.get(0);

		ensureCurrentlyValid(leaf);

		PKIXCertPathBuilderResult path = buildPathToDirectoryRoot(leaf, presented, directoryRoots(env));
		String trustAnchor = path.getTrustAnchor().getTrustedCert().getSubjectX500Principal().getName();

		env.putString(TRUST_ANCHOR_ENV_KEY, trustAnchor);

		logSuccess("The certificate the holder presented on the ping notification is within its validity period "
				+ "and chains to a certificate root published by the Directory",
			args("subjectdn", leaf.getSubjectX500Principal().getName(),
				"not_after", leaf.getNotAfter().toInstant().toString(),
				"trust_anchor", trustAnchor));

		return env;
	}

	private void ensureCurrentlyValid(X509Certificate leaf) {
		try {
			leaf.checkValidity();
		} catch (CertificateExpiredException e) {
			throw error("The certificate the holder presented on the ping notification has expired. The holder "
					+ "must deliver pings with a transport certificate that is currently valid.",
				args("subjectdn", leaf.getSubjectX500Principal().getName(),
					"not_after", leaf.getNotAfter().toInstant().toString()));
		} catch (CertificateNotYetValidException e) {
			throw error("The certificate the holder presented on the ping notification is not yet valid. The "
					+ "holder must deliver pings with a transport certificate that is currently valid.",
				args("subjectdn", leaf.getSubjectX500Principal().getName(),
					"not_before", leaf.getNotBefore().toInstant().toString()));
		}
	}

	private List<X509Certificate> directoryRoots(Environment env) {
		List<X509Certificate> roots = new ArrayList<>();
		for (JsonElement root : env.getObject(FetchDirectoryRootCertificates.ROOTS_ENV_KEY)
				.getAsJsonArray(FetchDirectoryRootCertificates.CERTIFICATES_KEY)) {
			roots.add(X509CertUtils.parse(OIDFJSON.getString(root)));
		}
		return roots;
	}

	/**
	 * Every certificate the Directory publishes is trusted, and any further certificates the holder sent after
	 * its leaf are offered as intermediates, so a path is found whether or not the holder sent its chain.
	 */
	private PKIXCertPathBuilderResult buildPathToDirectoryRoot(X509Certificate leaf, List<X509Certificate> presented,
			List<X509Certificate> roots) {
		Set<TrustAnchor> anchors = new HashSet<>();
		for (X509Certificate root : roots) {
			anchors.add(new TrustAnchor(root, null));
		}

		X509CertSelector target = new X509CertSelector();
		target.setCertificate(leaf);

		try {
			PKIXBuilderParameters parameters = new PKIXBuilderParameters(anchors, target);
			parameters.setRevocationEnabled(false);
			parameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(presented)));

			return (PKIXCertPathBuilderResult) CertPathBuilder.getInstance("PKIX").build(parameters);
		} catch (GeneralSecurityException e) {
			throw error("The certificate the holder presented on the ping notification does not chain to any "
					+ "certificate root published by the Directory. The holder must deliver pings with a transport "
					+ "certificate issued under the Directory's trust roots.", e,
				args("subjectdn", leaf.getSubjectX500Principal().getName(),
					"issuerdn", leaf.getIssuerX500Principal().getName(),
					"presented_certificates", presented.size()));
		}
	}
}
