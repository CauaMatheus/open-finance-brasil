package net.openid.conformance.pqc;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.ECKey;
import com.nimbusds.jose.util.Base64URL;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithContext;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.Ed25519Signer;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.pqc.crypto.mldsa.MLDSAPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.mldsa.MLDSAPublicKeyParameters;
import org.bouncycastle.pqc.crypto.mldsa.MLDSASigner;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.ECPrivateKeySpec;

/**
 * The raw signature primitives behind {@link PqcJWSSigner} and {@link PqcJWSVerifier}, working on the byte
 * encodings that appear in AKP JWKs and JWS signatures.
 *
 * <p>Pure ML-DSA follows RFC 9964: the JWS signing input is signed directly with an empty context.</p>
 *
 * <p>Composite ML-DSA follows RFC 10073 Section 3 as profiled by draft-ietf-jose-pq-composite-sigs-07, where the
 * application context is always empty:</p>
 * <pre>
 *   M'       = Prefix || Label || 0x00 || PH(M)
 *   mldsaSig = ML-DSA.Sign(mldsaSK, M', ctx = Label)
 *   tradSig  = Trad.Sign(tradSK, M')
 *   s        = mldsaSig || tradSig
 * </pre>
 */
public final class PqcSignatureOperations {

	private PqcSignatureOperations() {
	}

	/** Which components of a composite signature verified; lets a test report exactly what a wallet got wrong. */
	public record CompositeVerification(boolean mlDsaValid, boolean traditionalValid, String error) {

		public boolean isValid() {
			return error == null && mlDsaValid && traditionalValid;
		}

		static CompositeVerification malformed(String error) {
			return new CompositeVerification(false, false, error);
		}
	}

	// ---------------------------------------------------------------- ML-DSA

	public static byte[] mlDsaPublicKeyFromSeed(MlDsaParameterSet set, byte[] seed) {
		return mlDsaPrivateKey(set, seed).getPublicKey();
	}

	public static byte[] mlDsaSign(MlDsaParameterSet set, byte[] seed, byte[] message, byte[] context, SecureRandom random) throws JOSEException {
		MLDSASigner signer = new MLDSASigner();
		signer.init(true, new ParametersWithContext(new ParametersWithRandom(mlDsaPrivateKey(set, seed), random), context));
		signer.update(message, 0, message.length);
		try {
			return signer.generateSignature();
		} catch (CryptoException e) {
			throw new JOSEException("ML-DSA signing failed: " + e.getMessage(), e);
		}
	}

	public static boolean mlDsaVerify(MlDsaParameterSet set, byte[] publicKey, byte[] message, byte[] context, byte[] signature) {
		if (publicKey.length != set.getPublicKeyLength() || signature.length != set.getSignatureLength()) {
			return false;
		}
		MLDSASigner verifier = new MLDSASigner();
		verifier.init(false, new ParametersWithContext(new MLDSAPublicKeyParameters(set.getParameters(), publicKey), context));
		verifier.update(message, 0, message.length);
		return verifier.verifySignature(signature);
	}

	private static MLDSAPrivateKeyParameters mlDsaPrivateKey(MlDsaParameterSet set, byte[] seed) {
		if (seed.length != MlDsaParameterSet.SEED_LENGTH) {
			// BouncyCastle would silently treat any other length as an expanded key
			throw new IllegalArgumentException("ML-DSA private key must be the " + MlDsaParameterSet.SEED_LENGTH + "-byte seed, not " + seed.length + " bytes");
		}
		return new MLDSAPrivateKeyParameters(set.getParameters(), seed);
	}

	// ---------------------------------------------------------------- composite

	public static byte[] compositeMessageRepresentative(CompositeMlDsaAlgorithm alg, byte[] message) {
		byte[] digest;
		try {
			digest = MessageDigest.getInstance(alg.getPreHash()).digest(message);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		out.writeBytes(CompositeMlDsaAlgorithm.PREFIX);
		out.writeBytes(alg.getLabel());
		out.write(0); // len(ctx): the JOSE profile requires an empty application context
		out.writeBytes(digest);
		return out.toByteArray();
	}

	public static byte[] compositePublicKeyFromPrivate(CompositeMlDsaAlgorithm alg, byte[] privateKey) {
		checkLength("composite private key", privateKey, alg.getPrivateKeyLength());
		byte[] seed = Arrays.copyOfRange(privateKey, 0, MlDsaParameterSet.SEED_LENGTH);
		byte[] tradSK = Arrays.copyOfRange(privateKey, MlDsaParameterSet.SEED_LENGTH, privateKey.length);
		return Arrays.concatenate(
			mlDsaPublicKeyFromSeed(alg.getMlDsa(), seed),
			traditionalPublicKeyFromPrivate(alg.getTraditional(), tradSK));
	}

	public static byte[] compositeSign(CompositeMlDsaAlgorithm alg, byte[] privateKey, byte[] message, SecureRandom random) throws JOSEException {
		checkLength("composite private key", privateKey, alg.getPrivateKeyLength());
		byte[] seed = Arrays.copyOfRange(privateKey, 0, MlDsaParameterSet.SEED_LENGTH);
		byte[] tradSK = Arrays.copyOfRange(privateKey, MlDsaParameterSet.SEED_LENGTH, privateKey.length);
		byte[] mPrime = compositeMessageRepresentative(alg, message);
		byte[] mlDsaSig = mlDsaSign(alg.getMlDsa(), seed, mPrime, alg.getLabel(), random);
		byte[] tradSig = traditionalSign(alg.getTraditional(), tradSK, mPrime, random);
		return Arrays.concatenate(mlDsaSig, tradSig);
	}

	public static CompositeVerification compositeVerify(CompositeMlDsaAlgorithm alg, byte[] publicKey, byte[] message, byte[] signature) {
		MlDsaParameterSet mlDsa = alg.getMlDsa();
		if (publicKey.length != alg.getPublicKeyLength()) {
			return CompositeVerification.malformed("Composite public key is " + publicKey.length + " bytes, expected " + alg.getPublicKeyLength());
		}
		if (signature.length <= mlDsa.getSignatureLength()) {
			return CompositeVerification.malformed("Composite signature is " + signature.length + " bytes, too short to hold the " + mlDsa.getSignatureLength() + "-byte ML-DSA signature and a traditional signature");
		}
		byte[] mlDsaPK = Arrays.copyOfRange(publicKey, 0, mlDsa.getPublicKeyLength());
		byte[] tradPK = Arrays.copyOfRange(publicKey, mlDsa.getPublicKeyLength(), publicKey.length);
		byte[] mlDsaSig = Arrays.copyOfRange(signature, 0, mlDsa.getSignatureLength());
		byte[] tradSig = Arrays.copyOfRange(signature, mlDsa.getSignatureLength(), signature.length);

		byte[] mPrime = compositeMessageRepresentative(alg, message);
		// Verify both halves rather than stopping at the first failure, so a test can say which one was wrong
		boolean mlDsaValid = mlDsaVerify(mlDsa, mlDsaPK, mPrime, alg.getLabel(), mlDsaSig);
		boolean tradValid;
		try {
			tradValid = traditionalVerify(alg.getTraditional(), tradPK, mPrime, tradSig);
		} catch (IllegalArgumentException e) {
			return new CompositeVerification(mlDsaValid, false, e.getMessage());
		}
		return new CompositeVerification(mlDsaValid, tradValid, null);
	}

	// ---------------------------------------------------------------- traditional component

	static byte[] traditionalPublicKeyFromPrivate(TraditionalComponent trad, byte[] tradSK) {
		if (!trad.isEcdsa()) {
			checkLength("Ed25519 private key", tradSK, 32);
			return new Ed25519PrivateKeyParameters(tradSK, 0).generatePublicKey().getEncoded();
		}
		BigInteger d = ecdsaScalarFromPrivateKey(trad, tradSK);
		X9ECParameters params = CustomNamedCurves.getByName(trad.getCurve().getStdName());
		ECPoint q = params.getG().multiply(d).normalize();
		return q.getEncoded(false);
	}

	static byte[] traditionalSign(TraditionalComponent trad, byte[] tradSK, byte[] message, SecureRandom random) throws JOSEException {
		if (!trad.isEcdsa()) {
			checkLength("Ed25519 private key", tradSK, 32);
			Ed25519Signer signer = new Ed25519Signer();
			signer.init(true, new Ed25519PrivateKeyParameters(tradSK, 0));
			signer.update(message, 0, message.length);
			return signer.generateSignature();
		}
		try {
			KeyFactory kf = KeyFactory.getInstance("EC");
			PrivateKey key = kf.generatePrivate(new ECPrivateKeySpec(ecdsaScalarFromPrivateKey(trad, tradSK), trad.getCurve().toECParameterSpec()));
			Signature sig = Signature.getInstance(trad.getJcaSignatureAlgorithm());
			sig.initSign(key, random);
			sig.update(message);
			return sig.sign(); // JCA produces the DER Ecdsa-Sig-Value the composite format requires
		} catch (GeneralSecurityException e) {
			throw new JOSEException("ECDSA signing failed: " + e.getMessage(), e);
		}
	}

	/**
	 * @throws IllegalArgumentException if the public key is not a valid encoding (including an EC point that is not
	 * on the curve); a well-formed key with a bad signature returns false instead.
	 */
	static boolean traditionalVerify(TraditionalComponent trad, byte[] tradPK, byte[] message, byte[] signature) {
		if (!trad.isEcdsa()) {
			checkLength("Ed25519 public key", tradPK, 32);
			if (signature.length != 64) {
				return false;
			}
			Ed25519Signer verifier = new Ed25519Signer();
			verifier.init(false, new Ed25519PublicKeyParameters(tradPK, 0));
			verifier.update(message, 0, message.length);
			return verifier.verifySignature(signature);
		}
		PublicKey publicKey = ecdsaPublicKey(trad, tradPK);
		if (!isCanonicalDerEcdsaSignature(signature)) {
			// draft-ietf-jose-pq-composite-sigs-07 Section 4.2.1: any other encoding MUST be rejected
			return false;
		}
		try {
			Signature sig = Signature.getInstance(trad.getJcaSignatureAlgorithm());
			sig.initVerify(publicKey);
			sig.update(message);
			return sig.verify(signature);
		} catch (GeneralSecurityException e) {
			return false;
		}
	}

	static boolean isCanonicalDerEcdsaSignature(byte[] signature) {
		try {
			ASN1Primitive primitive = ASN1Primitive.fromByteArray(signature);
			if (!(primitive instanceof ASN1Sequence seq) || seq.size() != 2) {
				return false;
			}
			for (int i = 0; i < 2; i++) {
				if (!(seq.getObjectAt(i) instanceof ASN1Integer integer) || integer.getValue().signum() <= 0) {
					return false;
				}
			}
			return java.util.Arrays.equals(seq.getEncoded(ASN1Encoding.DER), signature);
		} catch (IOException | IllegalArgumentException e) {
			return false;
		}
	}

	private static PublicKey ecdsaPublicKey(TraditionalComponent trad, byte[] point) {
		int n = trad.getScalarLength();
		if (point.length != 1 + 2 * n || point[0] != 0x04) {
			throw new IllegalArgumentException("ECDSA public key must be an uncompressed " + (1 + 2 * n) + "-byte point starting 0x04");
		}
		try {
			// Nimbus rejects points that are not on the curve
			return new ECKey.Builder(trad.getCurve(),
				Base64URL.encode(Arrays.copyOfRange(point, 1, 1 + n)),
				Base64URL.encode(Arrays.copyOfRange(point, 1 + n, point.length)))
				.build().toECPublicKey();
		} catch (IllegalArgumentException | IllegalStateException | JOSEException e) {
			// ECKey.Builder.build() wraps the not-on-curve IllegalArgumentException in an IllegalStateException
			throw new IllegalArgumentException("ECDSA public key is not a valid point on " + trad.getCurve() + ": " + e.getMessage(), e);
		}
	}

	/** Extracts d from the fixed-form DER ECPrivateKey, rejecting any other encoding. */
	static BigInteger ecdsaScalarFromPrivateKey(TraditionalComponent trad, byte[] tradSK) {
		checkLength("ECDSA private key", tradSK, trad.getPrivateKeyLength());
		byte[] prefix = trad.getPrivateKeyPrefix();
		byte[] suffix = trad.getPrivateKeySuffix();
		int dEnd = prefix.length + trad.getScalarLength();
		if (!Arrays.areEqual(Arrays.copyOfRange(tradSK, 0, prefix.length), prefix)
			|| !Arrays.areEqual(Arrays.copyOfRange(tradSK, dEnd, tradSK.length), suffix)) {
			throw new IllegalArgumentException("ECDSA private key is not a DER ECPrivateKey for " + trad.getCurve()
				+ " with the curve parameters and without the public key");
		}
		BigInteger d = BigIntegers.fromUnsignedByteArray(tradSK, prefix.length, trad.getScalarLength());
		BigInteger order = CustomNamedCurves.getByName(trad.getCurve().getStdName()).getN();
		if (d.signum() <= 0 || d.compareTo(order) >= 0) {
			throw new IllegalArgumentException("ECDSA private scalar is out of range for " + trad.getCurve());
		}
		return d;
	}

	/** Encodes d as the fixed-form DER ECPrivateKey used inside a composite private key. */
	static byte[] ecdsaPrivateKeyFromScalar(TraditionalComponent trad, BigInteger d) {
		return Arrays.concatenate(trad.getPrivateKeyPrefix(),
			BigIntegers.asUnsignedByteArray(trad.getScalarLength(), d),
			trad.getPrivateKeySuffix());
	}

	private static void checkLength(String what, byte[] value, int expected) {
		if (value.length != expected) {
			throw new IllegalArgumentException(what + " is " + value.length + " bytes, expected " + expected);
		}
	}
}
