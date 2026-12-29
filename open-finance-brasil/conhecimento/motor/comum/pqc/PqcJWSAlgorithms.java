package net.openid.conformance.pqc;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.Requirement;

import java.util.Set;

/**
 * JWS algorithm identifiers for post-quantum and PQ/T hybrid signatures, which Nimbus does not define yet.
 *
 * <ul>
 *     <li>Pure ML-DSA: RFC 9964 (ML-DSA for JOSE and COSE).</li>
 *     <li>Composite ML-DSA + ECDSA/EdDSA: draft-ietf-jose-pq-composite-sigs-07, which takes the signing
 *     process from RFC 10073 (Composite ML-DSA for use in X.509).</li>
 * </ul>
 */
public final class PqcJWSAlgorithms {

	public static final JWSAlgorithm ML_DSA_44 = new JWSAlgorithm("ML-DSA-44", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_65 = new JWSAlgorithm("ML-DSA-65", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_87 = new JWSAlgorithm("ML-DSA-87", Requirement.OPTIONAL);

	public static final JWSAlgorithm ML_DSA_44_ES256 = new JWSAlgorithm("ML-DSA-44-ES256", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_65_ES256 = new JWSAlgorithm("ML-DSA-65-ES256", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_65_ES384 = new JWSAlgorithm("ML-DSA-65-ES384", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_87_ES384 = new JWSAlgorithm("ML-DSA-87-ES384", Requirement.OPTIONAL);
	public static final JWSAlgorithm ML_DSA_44_ED25519 = new JWSAlgorithm("ML-DSA-44-Ed25519", Requirement.OPTIONAL);

	public static final Set<JWSAlgorithm> ML_DSA = Set.of(ML_DSA_44, ML_DSA_65, ML_DSA_87);

	public static final Set<JWSAlgorithm> COMPOSITE = Set.of(
		ML_DSA_44_ES256, ML_DSA_65_ES256, ML_DSA_65_ES384, ML_DSA_87_ES384, ML_DSA_44_ED25519);

	public static final Set<JWSAlgorithm> ALL = Set.of(
		ML_DSA_44, ML_DSA_65, ML_DSA_87,
		ML_DSA_44_ES256, ML_DSA_65_ES256, ML_DSA_65_ES384, ML_DSA_87_ES384, ML_DSA_44_ED25519);

	private PqcJWSAlgorithms() {
	}

	/**
	 * Returns the PQC algorithm with this name, or null if it is not a PQC signature algorithm.
	 * JWSAlgorithm equality is by name, so this also accepts algorithms parsed by Nimbus from a header.
	 */
	public static JWSAlgorithm find(String name) {
		if (name == null) {
			return null;
		}
		for (JWSAlgorithm alg : ALL) {
			if (alg.getName().equals(name)) {
				return alg;
			}
		}
		return null;
	}

	public static boolean isPqc(JWSAlgorithm alg) {
		return alg != null && ALL.contains(alg);
	}
}
