package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.jwk.JWK;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.AbstractGetSigningKey;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class EnsureClientSigningKeyAlgMatchesCibaRequestSigningAlg extends AbstractGetSigningKey {

	public static final String CIBA_REQUEST_SIGNING_ALG = "PS256";

	@Override
	@PreEnvironment(required = "client_jwks")
	public Environment evaluate(Environment env) {
		JWK signingKey = getSigningKey("client", env.getObject("client_jwks"));
		String alg = Optional.ofNullable(signingKey.getAlgorithm()).map(Algorithm::getName).orElse(null);

		if (!CIBA_REQUEST_SIGNING_ALG.equals(alg)) {
			throw error("The signing key in the 'jwks' field of the 'Client' section in the test configuration does "
					+ "not have alg " + CIBA_REQUEST_SIGNING_ALG + ". The client registers "
					+ "backchannel_authentication_request_signing_alg as " + CIBA_REQUEST_SIGNING_ALG + ", as the "
					+ "Open Finance Brasil security profile requires, and the backchannel authentication request is "
					+ "signed with the alg of this key, so the two would disagree. Provide a "
					+ CIBA_REQUEST_SIGNING_ALG + " signing key",
				args("kid", signingKey.getKeyID(), "alg", alg, "expected_alg", CIBA_REQUEST_SIGNING_ALG));
		}

		logSuccess("The signing key in the test configuration has alg " + CIBA_REQUEST_SIGNING_ALG
				+ ", matching the backchannel_authentication_request_signing_alg the client registers",
			args("kid", signingKey.getKeyID(), "alg", alg));

		return env;
	}
}
