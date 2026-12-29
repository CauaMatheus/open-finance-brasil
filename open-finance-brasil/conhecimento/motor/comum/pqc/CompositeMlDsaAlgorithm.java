package net.openid.conformance.pqc;

import com.nimbusds.jose.JWSAlgorithm;

import java.nio.charset.StandardCharsets;

/**
 * The composite ML-DSA JWS algorithms from draft-ietf-jose-pq-composite-sigs-07 (Tables 4 and 6).
 *
 * <p>The pre-hash PH is a property of the composite, not of the traditional component: ML-DSA-65-ES256 pre-hashes
 * with SHA-512 and then ECDSA signs M' with SHA-256.</p>
 */
public enum CompositeMlDsaAlgorithm {

	ML_DSA_44_ES256(PqcJWSAlgorithms.ML_DSA_44_ES256, MlDsaParameterSet.ML_DSA_44, TraditionalComponent.ECDSA_P256,
		"SHA-256", "COMPSIG-MLDSA44-ECDSA-P256-SHA256"),
	ML_DSA_65_ES256(PqcJWSAlgorithms.ML_DSA_65_ES256, MlDsaParameterSet.ML_DSA_65, TraditionalComponent.ECDSA_P256,
		"SHA-512", "COMPSIG-MLDSA65-ECDSA-P256-SHA512"),
	ML_DSA_65_ES384(PqcJWSAlgorithms.ML_DSA_65_ES384, MlDsaParameterSet.ML_DSA_65, TraditionalComponent.ECDSA_P384,
		"SHA-512", "COMPSIG-MLDSA65-ECDSA-P384-SHA512"),
	ML_DSA_87_ES384(PqcJWSAlgorithms.ML_DSA_87_ES384, MlDsaParameterSet.ML_DSA_87, TraditionalComponent.ECDSA_P384,
		"SHA-512", "COMPSIG-MLDSA87-ECDSA-P384-SHA512"),
	ML_DSA_44_ED25519(PqcJWSAlgorithms.ML_DSA_44_ED25519, MlDsaParameterSet.ML_DSA_44, TraditionalComponent.ED25519,
		"SHA-512", "COMPSIG-MLDSA44-Ed25519-SHA512");

	/** "CompositeAlgorithmSignatures2025", RFC 10073 Section 2.2. */
	public static final byte[] PREFIX = "CompositeAlgorithmSignatures2025".getBytes(StandardCharsets.US_ASCII);

	private final JWSAlgorithm jwsAlgorithm;
	private final MlDsaParameterSet mlDsa;
	private final TraditionalComponent traditional;
	private final String preHash;
	private final byte[] label;

	CompositeMlDsaAlgorithm(JWSAlgorithm jwsAlgorithm, MlDsaParameterSet mlDsa, TraditionalComponent traditional, String preHash, String label) {
		this.jwsAlgorithm = jwsAlgorithm;
		this.mlDsa = mlDsa;
		this.traditional = traditional;
		this.preHash = preHash;
		this.label = label.getBytes(StandardCharsets.US_ASCII);
	}

	public static CompositeMlDsaAlgorithm forJWSAlgorithm(JWSAlgorithm alg) {
		for (CompositeMlDsaAlgorithm c : values()) {
			if (c.jwsAlgorithm.equals(alg)) {
				return c;
			}
		}
		return null;
	}

	public JWSAlgorithm getJwsAlgorithm() {
		return jwsAlgorithm;
	}

	public MlDsaParameterSet getMlDsa() {
		return mlDsa;
	}

	public TraditionalComponent getTraditional() {
		return traditional;
	}

	/** JCA MessageDigest name of the composite pre-hash PH. */
	public String getPreHash() {
		return preHash;
	}

	public byte[] getLabel() {
		return label.clone();
	}

	public int getPublicKeyLength() {
		return mlDsa.getPublicKeyLength() + traditional.getPublicKeyLength();
	}

	public int getPrivateKeyLength() {
		return MlDsaParameterSet.SEED_LENGTH + traditional.getPrivateKeyLength();
	}
}
