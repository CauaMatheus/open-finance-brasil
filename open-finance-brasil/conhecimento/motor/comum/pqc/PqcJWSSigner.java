package net.openid.conformance.pqc;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.jca.JCAContext;
import com.nimbusds.jose.util.Base64URL;

import java.security.SecureRandom;
import java.util.Set;

/**
 * A Nimbus signer for ML-DSA (RFC 9964) and composite ML-DSA (draft-ietf-jose-pq-composite-sigs-07) AKP keys,
 * so the existing {@code JWSObject.sign} / {@code SignedJWT.sign} code paths work unchanged.
 */
public class PqcJWSSigner implements JWSSigner {

	private final AKPKey key;
	private final JWSAlgorithm alg;
	private final JCAContext jcaContext = new JCAContext();

	public PqcJWSSigner(AKPKey key) throws JOSEException {
		if (!key.isPrivate()) {
			throw new JOSEException("An AKP signing key needs \"priv\"");
		}
		this.alg = key.getJWSAlgorithm();
		if (alg == null) {
			throw new JOSEException("AKP key \"alg\" " + key.getAlgorithm() + " is not a supported post-quantum signature algorithm");
		}
		this.key = key;
	}

	@Override
	public Base64URL sign(JWSHeader header, byte[] signingInput) throws JOSEException {
		if (!alg.equals(header.getAlgorithm())) {
			// RFC 9964 and the composite draft bind each key to exactly one algorithm
			throw new JOSEException("JWS header alg " + header.getAlgorithm() + " does not match the key's alg " + alg);
		}
		SecureRandom random = jcaContext.getSecureRandom() != null ? jcaContext.getSecureRandom() : new SecureRandom();
		byte[] privateKey = key.getPriv().decode();
		CompositeMlDsaAlgorithm composite = CompositeMlDsaAlgorithm.forJWSAlgorithm(alg);
		byte[] signature = composite != null
			? PqcSignatureOperations.compositeSign(composite, privateKey, signingInput, random)
			: PqcSignatureOperations.mlDsaSign(AKPKey.mlDsaParameterSet(alg), privateKey, signingInput, new byte[0], random);
		return Base64URL.encode(signature);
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
