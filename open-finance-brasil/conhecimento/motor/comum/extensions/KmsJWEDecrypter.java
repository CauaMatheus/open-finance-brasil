package net.openid.conformance.extensions;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEDecrypter;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.jca.JWEJCAContext;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.util.Base64URL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.kms.KmsClient;
import software.amazon.awssdk.services.kms.model.DecryptRequest;
import software.amazon.awssdk.services.kms.model.DecryptResponse;
import software.amazon.awssdk.services.kms.model.EncryptionAlgorithmSpec;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.GeneralSecurityException;
import java.util.Set;

/**
 * Decrypts a JWE whose content-encryption key was wrapped for an RSA key held in KMS: unwraps
 * the key via {@code kms:Decrypt}, then decrypts the content locally with the result.
 *
 * <p>Recognizes which JWKs it applies to by a naming convention: the JWK's private exponent
 * field holds the KMS key alias (base64url-encoded).
 */
public class KmsJWEDecrypter implements JWEDecrypter {

	private static final Logger LOG = LoggerFactory.getLogger(KmsJWEDecrypter.class);

	private static final int GCM_TAG_LENGTH_BITS = 128;

	private static volatile KmsClient configuredClient;
	private static volatile Set<String> allowedAliases = Set.of();

	private final KmsClient kmsClient;
	private final String keyAlias;

	public KmsJWEDecrypter(KmsClient kmsClient, String keyAlias) {
		this.kmsClient = kmsClient;
		this.keyAlias = keyAlias;
	}

	public static void configure(KmsClient kmsClient) {
		configuredClient = kmsClient;
	}

	/**
	 * Restricts {@link #tryCreate(JWK)} to only ever use KMS for one of these aliases, rather than
	 * trusting whatever alias a JWK happens to carry.
	 */
	public static void registerAllowedAliases(Set<String> aliases) {
		allowedAliases = Set.copyOf(aliases);
	}

	public static JWEDecrypter tryCreate(JWK jwk) {
		String alias = keyAliasOf(jwk);
		if (alias == null) {
			LOG.debug("Key is not KMS-backed, falling back to local decryption");
			return null;
		}
		if (configuredClient == null) {
			LOG.warn("Found a KMS-backed key (alias {}) but no KmsClient is configured - falling back to local decryption", alias);
			return null;
		}
		if (!allowedAliases.contains(alias)) {
			LOG.warn("Found a KMS-backed key (alias {}) that is not one of the configured decryption key aliases - falling back to local decryption", alias);
			return null;
		}
		LOG.info("Recognised a KMS-backed key, alias {}", alias);
		return new KmsJWEDecrypter(configuredClient, alias);
	}

	private static String keyAliasOf(JWK jwk) {
		if (!(jwk instanceof RSAKey)) {
			LOG.debug("Key is not an RSA key, can't be KMS-backed");
			return null;
		}
		Base64URL privateExponent = ((RSAKey) jwk).getPrivateExponent();
		if (privateExponent == null) {
			LOG.debug("RSA key has no private exponent(alias), can't be KMS-backed");
			return null;
		}
		String value = privateExponent.decodeToString();
		if (!value.startsWith("alias")) {
			LOG.debug("RSA key's private exponent is not a valid KMS alias");
			return null;
		}
		return value;
	}

	@Override
	public byte[] decrypt(JWEHeader header,
						  Base64URL encryptedKey, Base64URL iv, Base64URL cipherText, Base64URL authTag,
						  byte[] aad) throws JOSEException {

		byte[] contentEncryptionKey = unwrapContentEncryptionKey(header.getAlgorithm(), encryptedKey);
		LOG.info("Unwrapped the content encryption key via KMS, alias {}", keyAlias);

		byte[] plaintext = decryptContent(contentEncryptionKey, iv, cipherText, authTag, aad);
		LOG.info("Decrypted a JWE via KMS, alias {}", keyAlias);

		return plaintext;
	}

	private byte[] unwrapContentEncryptionKey(JWEAlgorithm algorithm, Base64URL encryptedKey) throws JOSEException {

		LOG.debug("Asking KMS to unwrap the content encryption key, alias {}", keyAlias);

		DecryptRequest request = DecryptRequest.builder()
			.keyId(keyAlias)
			.encryptionAlgorithm(algorithmFor(algorithm))
			.ciphertextBlob(SdkBytes.fromByteArray(encryptedKey.decode()))
			.build();

		DecryptResponse response;

		try {
			response = kmsClient.decrypt(request);
		} catch (RuntimeException e) {
			LOG.warn("KMS could not unwrap the content encryption key, alias {}", keyAlias, e);
			throw new JOSEException("KMS could not unwrap the content encryption key", e);
		}

		return response.plaintext().asByteArray();
	}

	private EncryptionAlgorithmSpec algorithmFor(JWEAlgorithm alg) throws JOSEException {
		if (JWEAlgorithm.RSA_OAEP.equals(alg)) {
			return EncryptionAlgorithmSpec.RSAES_OAEP_SHA_1;
		}
		throw new JOSEException("Unsupported JWE algorithm for KMS decryption: " + alg);
	}

	private byte[] decryptContent(byte[] contentEncryptionKey,
								  Base64URL iv, Base64URL cipherText, Base64URL authTag,
								  byte[] aad) throws JOSEException {

		byte[] cipherTextAndTag = concat(cipherText.decode(), authTag.decode());

		try {
			Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
			cipher.init(Cipher.DECRYPT_MODE,
				new SecretKeySpec(contentEncryptionKey, "AES"),
				new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv.decode()));
			cipher.updateAAD(aad);
			return cipher.doFinal(cipherTextAndTag);
		} catch (GeneralSecurityException e) {
			LOG.warn("KMS unwrapped the content encryption key, but local AES-GCM decryption failed, alias {}", keyAlias, e);
			throw new JOSEException("Could not decrypt JWE content", e);
		}
	}

	private byte[] concat(byte[] cipherTextBytes, byte[] authTagBytes) {
		byte[] result = new byte[cipherTextBytes.length + authTagBytes.length];
		System.arraycopy(cipherTextBytes, 0, result, 0, cipherTextBytes.length);
		System.arraycopy(authTagBytes, 0, result, cipherTextBytes.length, authTagBytes.length);
		return result;
	}

	@Override
	public Set<JWEAlgorithm> supportedJWEAlgorithms() {
		return Set.of(JWEAlgorithm.RSA_OAEP);
	}

	@Override
	public Set<EncryptionMethod> supportedEncryptionMethods() {
		return Set.of(EncryptionMethod.A256GCM);
	}

	@Override
	public JWEJCAContext getJCAContext() {
		return new JWEJCAContext();
	}
}
