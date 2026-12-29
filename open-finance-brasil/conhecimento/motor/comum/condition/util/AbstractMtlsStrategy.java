package net.openid.conformance.condition.util;

import com.nimbusds.jose.crypto.bc.BouncyCastleProviderSingleton;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractMtlsStrategy implements KeystoreStrategy {

	private static final Logger LOG = LoggerFactory.getLogger(AbstractMtlsStrategy.class);
	private static Map<String, KeystoreStrategy> mtlsStrategies = new HashMap<>();

	protected static PrivateKey generatePrivateKeyFromDER(byte[] keyBytes) throws IOException {
		ASN1Primitive keyObject;
		try (ASN1InputStream bIn = new ASN1InputStream(new ByteArrayInputStream(keyBytes))) {
			keyObject = bIn.readObject().toASN1Primitive();
		}

		PrivateKeyInfo pki = privateKeyInfoFrom(keyObject);
		return new JcaPEMKeyConverter().setProvider(BouncyCastleProviderSingleton.getInstance()).getPrivateKey(pki);
	}

	private static PrivateKeyInfo privateKeyInfoFrom(ASN1Primitive keyObject) throws IOException {
		try {
			return PrivateKeyInfo.getInstance(keyObject);
		} catch (IllegalArgumentException e) {
			// Continue below: the key may be a legacy PKCS#1 RSA or SEC1 EC structure.
		}

		try {
			RSAPrivateKey rsa = RSAPrivateKey.getInstance(keyObject);
			return new PrivateKeyInfo(
				new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE),
				rsa);
		} catch (IllegalArgumentException | ClassCastException e) {
			// Continue below.
		}

		ECPrivateKey ec = ECPrivateKey.getInstance(keyObject);
		return new PrivateKeyInfo(
			new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, ec.getParametersObject()),
			ec);
	}

	protected static X509Certificate generateCertificateFromDER(byte[] certBytes) throws CertificateException {
		CertificateFactory factory = CertificateFactory.getInstance("X.509");

		return (X509Certificate) factory.generateCertificate(new ByteArrayInputStream(certBytes));
	}

	protected static List<X509Certificate> generateCertificateChainFromDER(byte[] chainBytes) throws CertificateException {
		CertificateFactory factory = CertificateFactory.getInstance("X.509");

		ArrayList<X509Certificate> chain = new ArrayList<>();
		ByteArrayInputStream in = new ByteArrayInputStream(chainBytes);
		while (in.available() > 0) {
			chain.add((X509Certificate) factory.generateCertificate(in));
		}

		return chain;
	}

	public static void register(String providerName, KeystoreStrategy strategy) {
		LOG.info("Keystore strategy {} registered. ({})", providerName, strategy.getClass().getName());
		mtlsStrategies.put(providerName, strategy);
	}

	public static KeystoreStrategy forName(String name) {
		LOG.info("Looking up keystore strategy {}", name);
		if(mtlsStrategies.containsKey(name)) {
			return mtlsStrategies.get(name);
		}
		throw new RuntimeException("No alternate mtls strategy called " + name + " is configured");
	}

}
