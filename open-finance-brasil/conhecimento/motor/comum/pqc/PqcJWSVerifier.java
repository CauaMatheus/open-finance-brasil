package net.openid.conformance.pqc;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.jca.JCAContext;
import com.nimbusds.jose.util.Base64URL;

import java.util.Set;

/**
 * A Nimbus verifier for ML-DSA (RFC 9964) and composite ML-DSA (draft-ietf-jose-pq-composite-sigs-07) AKP keys.
 *
 * <p>For composite signatures, {@link #getLastCompositeVerification()} says which component failed, so a test can
 * tell a wallet that ignored the ML-DSA half from one that ignored the traditional half. That makes an instance
 * stateful: use one per verification rather than sharing it between threads.</p>
 */
public class PqcJWSVerifier implements JWSVerifier {

	private final AKPKey key;
	private final JWSAlgorithm alg;
	private final JCAContext jcaContext = new JCAContext();
	private PqcSignatureOperations.CompositeVerification lastCompositeVerification;

	public PqcJWSVerifier(AKPKey key) throws JOSEException {
		this.alg = key.getJWSAlgorithm();
		if (alg == null) {
			throw new JOSEException("AKP key \"alg\" " + key.getAlgorithm() + " is not a supported post-quantum signature algorithm");
		}
		this.key = key;
	}

	@Override
	public boolean verify(JWSHeader header, byte[] signingInput, Base64URL signature) throws JOSEException {
		lastCompositeVerification = null;
		if (!alg.equals(header.getAlgorithm())) {
			return false;
		}
		// RFC 7515 4.1.11: no "crit" extension is understood here, so a JWS that names one must be rejected
		if (header.getCriticalParams() != null && !header.getCriticalParams().isEmpty()) {
			return false;
		}
		byte[] publicKey = key.getPub().decode();
		byte[] sig = signature.decode();
		CompositeMlDsaAlgorithm composite = CompositeMlDsaAlgorithm.forJWSAlgorithm(alg);
		if (composite != null) {
			lastCompositeVerification = PqcSignatureOperations.compositeVerify(composite, publicKey, signingInput, sig);
			return lastCompositeVerification.isValid();
		}
		return PqcSignatureOperations.mlDsaVerify(AKPKey.mlDsaParameterSet(alg), publicKey, signingInput, new byte[0], sig);
	}

	/** The component results of the last composite verify call; null after a pure ML-DSA verify or an alg mismatch. */
	public PqcSignatureOperations.CompositeVerification getLastCompositeVerification() {
		return lastCompositeVerification;
	}

	@Override
	public Set<JWSAlgorithm> supportedJWSAlgorithms() {
		return Set.of(alg);
	}

	@Override
	public JCAContext getJCAContext() {
		return jcaContext;
	}
}
