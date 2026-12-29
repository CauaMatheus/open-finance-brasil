package net.openid.conformance.extensions;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.bc.BouncyCastleProviderSingleton;
import com.nimbusds.jose.crypto.factories.DefaultJWSSignerFactory;
import com.nimbusds.jose.jca.JCAContext;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.produce.JWSSignerFactory;
import net.openid.conformance.pqc.AKPKey;
import net.openid.conformance.pqc.PqcJWSSigner;

import java.util.HashSet;
import java.util.Set;

/**
 * This class allows alternative JWS Signers, such as those using private keys
 * backed by an HSM or cloud service to be used.
 */
public class MultiJWSSignerFactory implements JWSSignerFactory {

	private static MultiJWSSignerFactory INSTANCE = new MultiJWSSignerFactory();

	private Set<AlternateJWSSignerFactory> alternateJWSSigners = new HashSet<>();
	private JWSSignerFactory defaultFactory = new DefaultJWSSignerFactory();

	public static MultiJWSSignerFactory getInstance() {
		return INSTANCE;
	}

	@Override
	public JWSSigner createJWSSigner(JWK jwk) throws JOSEException {
		for(AlternateJWSSignerFactory alternate: alternateJWSSigners) {
			if(alternate.canSignWith(jwk)) {
				return alternate.createJWSSigner(jwk);
			}
		}
		if (jwk instanceof AKPKey akp) {
			// post-quantum (RFC 9964 ML-DSA, composite ML-DSA): Nimbus has no signer for AKP keys
			return new PqcJWSSigner(akp);
		}
		return pinSoftwareProvider(defaultFactory.createJWSSigner(jwk));
	}

	@Override
	public JWSSigner createJWSSigner(JWK jwk, JWSAlgorithm jwsAlgorithm) throws JOSEException {
		for(AlternateJWSSignerFactory alternate: alternateJWSSigners) {
			if(alternate.canSignWith(jwk)) {
				return alternate.createJWSSigner(jwk, jwsAlgorithm);
			}
		}
		if (jwk instanceof AKPKey akp) {
			// post-quantum (RFC 9964 ML-DSA, composite ML-DSA): Nimbus has no signer for AKP keys.
			// The key is bound to one algorithm, and PqcJWSSigner rejects a header alg that differs from it.
			return new PqcJWSSigner(akp);
		}
		return pinSoftwareProvider(defaultFactory.createJWSSigner(jwk, jwsAlgorithm));
	}

	@Override
	public Set<JWSAlgorithm> supportedJWSAlgorithms() {
		return defaultFactory.supportedJWSAlgorithms();
	}

	@Override
	public JCAContext getJCAContext() {
		return defaultFactory.getJCAContext();
	}

	private static JWSSigner pinSoftwareProvider(JWSSigner signer) {
		if (signer instanceof RSASSASigner) {
			signer.getJCAContext().setProvider(BouncyCastleProviderSingleton.getInstance());
		}
		return signer;
	}

	/**
	 * Hook for registering an alternative
	 * @param factory
	 */
	public void registerAlternative(AlternateJWSSignerFactory factory) {
		alternateJWSSigners.add(factory);
	}

	public void deRegisterAlternative(AlternateJWSSignerFactory factory) {
		alternateJWSSigners.remove(factory);
	}

	public void clearAlternatives() {
		alternateJWSSigners.clear();
	}

}
