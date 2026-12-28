package net.openid.conformance.openbanking_brasil.testmodules.support.credentials;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.crypto.bc.BouncyCastleProviderSingleton;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.RSAKey;
import net.openid.conformance.condition.util.PEMFormatter;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Base64;

/**
 * Builds a signing JWK from a plain PEM RSA private key.
 */
public class SigningJwkBuilder {

	private static final Logger LOG = LoggerFactory.getLogger(SigningJwkBuilder.class);

	public JsonObject build(String signingKeyPem, String kid) {
		RSAPrivateCrtKey privateKey = parsePrivateKey(signingKeyPem);

		try {
			RSAPublicKey publicKey = (RSAPublicKey) KeyFactory.getInstance("RSA")
				.generatePublic(new RSAPublicKeySpec(privateKey.getModulus(), privateKey.getPublicExponent()));

			RSAKey.Builder builder = new RSAKey.Builder(publicKey)
				.privateKey(privateKey)
				.keyUse(KeyUse.SIGNATURE)
				.algorithm(JWSAlgorithm.PS256);

			RSAKey jwk = (kid != null ? builder.keyID(kid) : builder.keyIDFromThumbprint()).build();

			JsonArray keys = new JsonArray();
			JsonElement keyElement = JsonParser.parseString(jwk.toJSONString());
			keys.add(keyElement);
			JsonObject keySet = new JsonObject();
			keySet.add("keys", keys);
			return keySet;
		} catch (Exception e) {
			throw new IllegalStateException("Could not build the signing JWK from the configured private key", e);
		}
	}

	private RSAPrivateCrtKey parsePrivateKey(String signingKeyPem) {
		try {
			byte[] derBytes = Base64.getDecoder().decode(PEMFormatter.stripPEM(signingKeyPem));

			ASN1Primitive keyObject;
			try (ASN1InputStream asn1InputStream = new ASN1InputStream(derBytes)) {
				keyObject = asn1InputStream.readObject().toASN1Primitive();
			}

			PrivateKeyInfo privateKeyInfo = privateKeyInfoFrom(keyObject);
			return (RSAPrivateCrtKey) new JcaPEMKeyConverter()
				.setProvider(BouncyCastleProviderSingleton.getInstance())
				.getPrivateKey(privateKeyInfo);
		} catch (IOException | RuntimeException e) {
			throw new IllegalStateException("Could not parse the configured signing private key", e);
		}
	}

	private PrivateKeyInfo privateKeyInfoFrom(ASN1Primitive keyObject) throws IOException {
		try {
			return PrivateKeyInfo.getInstance(keyObject);
		} catch (IllegalArgumentException e) {
			LOG.debug("Signing key is not a PKCS#8 PrivateKeyInfo structure, trying PKCS#1 RSA instead", e);
		}

		RSAPrivateKey rsa = RSAPrivateKey.getInstance(keyObject);
		return new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE), rsa);
	}
}
