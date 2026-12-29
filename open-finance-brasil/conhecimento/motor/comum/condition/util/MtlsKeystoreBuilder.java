package net.openid.conformance.condition.util;

import com.google.gson.JsonObject;
import net.openid.conformance.logging.TestInstanceEventLog;
import net.openid.conformance.testmodule.Environment;

import javax.net.ssl.KeyManager;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;

public class MtlsKeystoreBuilder {

	private static KeystoreStrategy defaultStrategy = new DefaultMtlsStrategy();
	private static KeystoreStrategy kmsStrategy = new AwsKmsMtlsStrategy();

	public static KeyManager[] configureMtls(Environment env, TestInstanceEventLog log) throws CertificateException, InvalidKeySpecException, NoSuchAlgorithmException, KeyStoreException, IOException, UnrecoverableKeyException {
		JsonObject mtls  = env.getObject("mutual_tls_authentication");
		if(!mtls.has("alias")) {
			return defaultStrategy.process(env, log);
		} else {
			log.log("MtlsKeystoreBuilder", "Using alternate keystore");
			return kmsStrategy.process(env, log);
		}
	}
}
