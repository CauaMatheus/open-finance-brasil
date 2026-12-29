package net.openid.conformance.condition.util;

import net.openid.conformance.testmodule.Environment;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;

import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;

/**
 * The JDK's own TLS stack, with mTLS from {@link MtlsKeystoreBuilder} when the test configuration has a client
 * certificate. This is the socket factory AbstractCondition.createHttpClient built before the strategies existed,
 * moved here unchanged.
 */
public class ClassicalTlsSocketFactoryStrategy implements TlsSocketFactoryStrategy {

	private static final String[] MTLS_CIPHER_SUITES = {
		"TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384" };

	@Override
	public boolean appliesTo(Environment env) {
		return true;
	}

	@Override
	public SSLConnectionSocketFactory build(TlsSocketFactoryRequest request) throws GeneralSecurityException, IOException {
		Environment env = request.env();

		KeyManager[] km = null;
		String[] suites = null;
		if (env.containsObject("mutual_tls_authentication")) {
			km = MtlsKeystoreBuilder.configureMtls(env, request.log());
			suites = MTLS_CIPHER_SUITES;
		}

		SSLContext sc = SSLContext.getInstance("TLS");
		sc.init(km, request.trustManagers(), new SecureRandom());

		return SSLConnectionSocketFactoryBuilder.create()
			.setSslContext(sc)
			.setTlsVersions(request.restrictAllowedTLSVersions() ? new String[] {"TLSv1.2", "TLSv1.3"} : null)
			.setHostnameVerifier(NoopHostnameVerifier.INSTANCE)
			.setCiphers(suites)
			.build();
	}
}
