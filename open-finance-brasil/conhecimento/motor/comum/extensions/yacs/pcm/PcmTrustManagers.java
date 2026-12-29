package net.openid.conformance.extensions.yacs.pcm;

import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

public final class PcmTrustManagers {

	private PcmTrustManagers() {
	}

	// null falls back to the JVM trust store; a PEM bundle pins the PCM CA (needed for private CAs and the local mock)
	public static TrustManager[] fromPemBundle(String caPath) {
		if (caPath == null || caPath.isBlank()) {
			return null;
		}
		try (InputStream in = new FileInputStream(caPath)) {
			KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
			trustStore.load(null);
			for (Certificate ca : CertificateFactory.getInstance("X.509").generateCertificates(in)) {
				trustStore.setCertificateEntry(((X509Certificate) ca).getSubjectX500Principal().getName(), ca);
			}
			TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
			tmf.init(trustStore);
			return tmf.getTrustManagers();
		} catch (IOException | GeneralSecurityException e) {
			throw new IllegalStateException("Failed to load PCM CA bundle from " + caPath, e);
		}
	}
}
