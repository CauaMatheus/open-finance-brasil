package net.openid.conformance.extensions;

import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEDecrypter;
import com.nimbusds.jose.jwk.JWK;
import net.openid.conformance.util.JWEUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Picks the right {@link JWEDecrypter} for a given key: KMS-backed if the key is KMS-backed and
 * KMS decryption has been configured, otherwise the normal local decrypter.
 */
public class JWEDecrypterResolver {

	private JWEDecrypterResolver() {
	}

	private static final Logger LOG = LoggerFactory.getLogger(JWEDecrypterResolver.class);

	public static JWEDecrypter resolve(Algorithm algorithm, JWK decryptionKey) throws JOSEException {
		JWEDecrypter decrypter = KmsJWEDecrypter.tryCreate(decryptionKey);
		if (decrypter != null) {
			LOG.debug("Resolved a KMS-backed decrypter");
			return decrypter;
		}
		LOG.debug("Resolved a local decrypter");
		return JWEUtil.createDecrypter(algorithm, decryptionKey);
	}
}
