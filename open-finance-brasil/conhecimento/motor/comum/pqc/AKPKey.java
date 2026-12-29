package net.openid.conformance.pqc;

import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.Requirement;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.KeyOperation;
import com.nimbusds.jose.jwk.KeyRevocation;
import com.nimbusds.jose.jwk.KeyType;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.util.Base64;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.JSONObjectUtils;
import net.openid.conformance.pqc.hpke.HpkeKem;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.util.Arrays;

import java.math.BigInteger;
import java.net.URI;
import java.security.SecureRandom;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * An "AKP" (Algorithm Key Pair) JWK, RFC 9964 Section 3: a key whose "alg" fixes how "pub" and "priv" are
 * encoded. It carries pure ML-DSA keys, composite ML-DSA keys (draft-ietf-jose-pq-composite-sigs) and the ML-KEM
 * and PQ/T hybrid HPKE keys of draft-ietf-jose-hpke-pq-pqt.
 *
 * <p>Nimbus does not know this key type: {@code JWK.parse} rejects it and {@code JWKSet.parse} silently drops it,
 * so AKP keys must be parsed with {@link #parse(Map)}.</p>
 *
 * <p>For the algorithms in {@link PqcJWSAlgorithms} and {@link HpkeJWEAlgorithm}, the constructor checks the
 * lengths of "pub" and "priv" and that "priv" really is the private half of "pub". Other algorithms are carried
 * without checks.</p>
 */
public final class AKPKey extends JWK {

	private static final long serialVersionUID = 1L;

	public static final KeyType AKP = new KeyType("AKP", Requirement.OPTIONAL);

	private final Base64URL pub;
	private final Base64URL priv;

	public AKPKey(Algorithm alg, Base64URL pub, Base64URL priv, KeyUse use, Set<KeyOperation> ops, String kid,
				  List<Base64> x5c, KeyRevocation revocation) {
		this(alg, pub, priv, use, ops, kid, null, null, null, x5c, revocation);
	}

	public AKPKey(Algorithm alg, Base64URL pub, Base64URL priv, KeyUse use, Set<KeyOperation> ops, String kid,
				  URI x5u, Base64URL x5t, Base64URL x5t256, List<Base64> x5c, KeyRevocation revocation) {
		super(AKP, use, ops, Objects.requireNonNull(alg, "AKP keys require \"alg\""), kid,
			x5u, x5t, x5t256, x5c, null, null, null, revocation, null);
		this.pub = Objects.requireNonNull(pub, "AKP keys require \"pub\"");
		this.priv = priv;
		validateKeyMaterial();
	}

	public AKPKey(Algorithm alg, Base64URL pub, Base64URL priv, String kid) {
		this(alg, pub, priv, null, null, kid, null, null);
	}

	/**
	 * Generates a fresh key for a {@link PqcJWSAlgorithms} signature algorithm or a {@link HpkeJWEAlgorithm}
	 * encryption algorithm, with its JWK thumbprint as "kid".
	 */
	public static AKPKey generate(Algorithm alg, SecureRandom random) throws JOSEException {
		byte[] privateKey;
		byte[] publicKey;
		HpkeJWEAlgorithm hpke = alg == null ? null : HpkeJWEAlgorithm.find(alg.getName());
		CompositeMlDsaAlgorithm composite = alg instanceof JWSAlgorithm jws ? CompositeMlDsaAlgorithm.forJWSAlgorithm(jws) : null;
		if (hpke != null) {
			HpkeKem.KeyPair keyPair = hpke.getKem().generateKeyPair(random);
			privateKey = keyPair.privateKey();
			publicKey = keyPair.publicKey();
			alg = hpke.getJweAlgorithm();
		} else if (composite != null) {
			byte[] seed = randomBytes(random, MlDsaParameterSet.SEED_LENGTH);
			TraditionalComponent trad = composite.getTraditional();
			byte[] tradSK;
			if (trad.isEcdsa()) {
				BigInteger order = CustomNamedCurves.getByName(trad.getCurve().getStdName()).getN();
				BigInteger d;
				do {
					d = new BigInteger(order.bitLength(), random);
				} while (d.signum() == 0 || d.compareTo(order) >= 0);
				tradSK = PqcSignatureOperations.ecdsaPrivateKeyFromScalar(trad, d);
			} else {
				tradSK = new Ed25519PrivateKeyParameters(random).getEncoded();
			}
			privateKey = Arrays.concatenate(seed, tradSK);
			publicKey = PqcSignatureOperations.compositePublicKeyFromPrivate(composite, privateKey);
		} else {
			MlDsaParameterSet set = alg instanceof JWSAlgorithm jws ? mlDsaParameterSet(jws) : null;
			if (set == null) {
				throw new JOSEException("Not a post-quantum signature or HPKE encryption algorithm: " + alg);
			}
			privateKey = randomBytes(random, MlDsaParameterSet.SEED_LENGTH);
			publicKey = PqcSignatureOperations.mlDsaPublicKeyFromSeed(set, privateKey);
		}
		AKPKey withoutKid = new AKPKey(alg, Base64URL.encode(publicKey), Base64URL.encode(privateKey), null);
		return new AKPKey(alg, withoutKid.pub, withoutKid.priv, withoutKid.computeThumbprint().toString());
	}

	public static AKPKey parse(String json) throws ParseException {
		return parse(JSONObjectUtils.parse(json));
	}

	public static AKPKey parse(Map<String, Object> json) throws ParseException {
		String kty = JSONObjectUtils.getString(json, "kty");
		if (!AKP.getValue().equals(kty)) {
			throw new ParseException("The key type \"kty\" must be AKP, not " + kty, 0);
		}
		String alg = JSONObjectUtils.getString(json, "alg");
		if (alg == null) {
			throw new ParseException("AKP keys require \"alg\"", 0);
		}
		Base64URL pub = JSONObjectUtils.getBase64URL(json, "pub");
		if (pub == null) {
			throw new ParseException("AKP keys require \"pub\"", 0);
		}
		Base64URL priv = JSONObjectUtils.getBase64URL(json, "priv");

		String use = JSONObjectUtils.getString(json, "use");
		List<String> ops = JSONObjectUtils.getStringList(json, "key_ops");
		List<String> x5cStrings = JSONObjectUtils.getStringList(json, "x5c");
		List<Base64> x5c = null;
		if (x5cStrings != null) {
			x5c = new ArrayList<>();
			for (String s : x5cStrings) {
				x5c.add(new Base64(s));
			}
		}
		Map<String, Object> revoked = JSONObjectUtils.getJSONObject(json, "revoked");

		Algorithm algorithm = PqcJWSAlgorithms.find(alg);
		if (algorithm == null) {
			HpkeJWEAlgorithm hpke = HpkeJWEAlgorithm.find(alg);
			algorithm = hpke != null ? hpke.getJweAlgorithm() : new Algorithm(alg);
		}
		try {
			return new AKPKey(algorithm, pub, priv,
				use == null ? null : KeyUse.parse(use),
				ops == null ? null : KeyOperation.parse(ops),
				JSONObjectUtils.getString(json, "kid"),
				JSONObjectUtils.getURI(json, "x5u"),
				JSONObjectUtils.getBase64URL(json, "x5t"),
				JSONObjectUtils.getBase64URL(json, "x5t#S256"),
				x5c,
				revoked == null ? null : KeyRevocation.parse(revoked));
		} catch (RuntimeException e) {
			// invalid key material: IllegalArgumentException from the checks here, or whatever BouncyCastle throws
			// while deriving a public key
			throw new ParseException(e.getMessage(), 0);
		}
	}

	public Base64URL getPub() {
		return pub;
	}

	public Base64URL getPriv() {
		return priv;
	}

	/** The HPKE encryption algorithm this key is for, or null if "alg" is not a {@link HpkeJWEAlgorithm}. */
	public HpkeJWEAlgorithm getHpkeAlgorithm() {
		return getAlgorithm() == null ? null : HpkeJWEAlgorithm.find(getAlgorithm().getName());
	}

	/** The signature algorithm this key is for, or null if "alg" is not a {@link PqcJWSAlgorithms} algorithm. */
	public JWSAlgorithm getJWSAlgorithm() {
		return getAlgorithm() == null ? null : PqcJWSAlgorithms.find(getAlgorithm().getName());
	}

	@Override
	public LinkedHashMap<String, ?> getRequiredParams() {
		// RFC 9964 Section 6: the thumbprint members are alg, kty and pub, in that (lexicographic) order
		LinkedHashMap<String, String> params = new LinkedHashMap<>();
		params.put("alg", getAlgorithm().getName());
		params.put("kty", AKP.getValue());
		params.put("pub", pub.toString());
		return params;
	}

	@Override
	public boolean isPrivate() {
		return priv != null;
	}

	@Override
	public AKPKey toPublicJWK() {
		return new AKPKey(getAlgorithm(), pub, null, getKeyUse(), getKeyOperations(), getKeyID(),
			getX509CertURL(), getX509CertThumbprint(), getX509CertSHA256Thumbprint(), getX509CertChain(), getKeyRevocation());
	}

	@Override
	public AKPKey toRevokedJWK(KeyRevocation keyRevocation) {
		if (getKeyRevocation() != null) {
			throw new IllegalStateException("Already revoked");
		}
		return new AKPKey(getAlgorithm(), pub, priv, getKeyUse(), getKeyOperations(), getKeyID(),
			getX509CertURL(), getX509CertThumbprint(), getX509CertSHA256Thumbprint(), getX509CertChain(),
			Objects.requireNonNull(keyRevocation));
	}

	@Override
	public int size() {
		return pub.decode().length * 8;
	}

	@Override
	public Map<String, Object> toJSONObject() {
		Map<String, Object> o = super.toJSONObject();
		o.put("pub", pub.toString());
		if (priv != null) {
			o.put("priv", priv.toString());
		}
		return o;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof AKPKey other) || !super.equals(o)) {
			return false;
		}
		return pub.equals(other.pub) && Objects.equals(priv, other.priv);
	}

	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), pub, priv);
	}

	static MlDsaParameterSet mlDsaParameterSet(JWSAlgorithm alg) {
		if (PqcJWSAlgorithms.ML_DSA_44.equals(alg)) {
			return MlDsaParameterSet.ML_DSA_44;
		}
		if (PqcJWSAlgorithms.ML_DSA_65.equals(alg)) {
			return MlDsaParameterSet.ML_DSA_65;
		}
		if (PqcJWSAlgorithms.ML_DSA_87.equals(alg)) {
			return MlDsaParameterSet.ML_DSA_87;
		}
		return null;
	}

	private void validateKeyMaterial() {
		HpkeJWEAlgorithm hpke = getHpkeAlgorithm();
		if (hpke != null) {
			validateHpkeKeyMaterial(hpke);
			return;
		}
		JWSAlgorithm alg = getJWSAlgorithm();
		if (alg == null) {
			return;
		}
		byte[] pubBytes = pub.decode();
		byte[] derivedPub;
		CompositeMlDsaAlgorithm composite = CompositeMlDsaAlgorithm.forJWSAlgorithm(alg);
		if (composite != null) {
			checkLength("pub", pubBytes, composite.getPublicKeyLength(), alg);
			if (priv == null) {
				return;
			}
			byte[] privBytes = priv.decode();
			checkLength("priv", privBytes, composite.getPrivateKeyLength(), alg);
			derivedPub = PqcSignatureOperations.compositePublicKeyFromPrivate(composite, privBytes);
		} else {
			MlDsaParameterSet set = mlDsaParameterSet(alg);
			checkLength("pub", pubBytes, set.getPublicKeyLength(), alg);
			if (priv == null) {
				return;
			}
			byte[] privBytes = priv.decode();
			checkLength("priv", privBytes, MlDsaParameterSet.SEED_LENGTH, alg);
			derivedPub = PqcSignatureOperations.mlDsaPublicKeyFromSeed(set, privBytes);
		}
		if (!Arrays.areEqual(derivedPub, pubBytes)) {
			throw new IllegalArgumentException("The AKP \"pub\" is not the public key of \"priv\" for " + alg);
		}
	}

	private void validateHpkeKeyMaterial(HpkeJWEAlgorithm hpke) {
		HpkeKem kem = hpke.getKem();
		byte[] pubBytes = pub.decode();
		checkLength("pub", pubBytes, kem.getNpk(), hpke.getJweAlgorithm());
		if (priv == null) {
			return;
		}
		byte[] privBytes = priv.decode();
		// draft-ietf-hpke-pq-05: the private key is the seed (64 bytes for ML-KEM, 32 for the hybrids)
		checkLength("priv", privBytes, kem.getNsk(), hpke.getJweAlgorithm());
		if (!Arrays.areEqual(kem.publicKeyFromPrivate(privBytes), pubBytes)) {
			throw new IllegalArgumentException("The AKP \"pub\" is not the public key of \"priv\" for " + hpke.getName());
		}
	}

	private static void checkLength(String member, byte[] value, int expected, Algorithm alg) {
		if (value.length != expected) {
			throw new IllegalArgumentException("The AKP \"" + member + "\" for " + alg + " must be " + expected + " bytes, not " + value.length);
		}
	}

	private static byte[] randomBytes(SecureRandom random, int length) {
		byte[] bytes = new byte[length];
		random.nextBytes(bytes);
		return bytes;
	}
}
