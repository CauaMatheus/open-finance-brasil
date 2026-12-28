package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.client.AddClientAssertionToRequest;
import net.openid.conformance.condition.client.CreateClientAuthenticationAssertionClaims;
import net.openid.conformance.condition.client.SetClientAuthenticationAudTokenEndpointToBackchannelAuthenticationEndpoint;
import net.openid.conformance.condition.client.SignClientAuthenticationAssertion;
import net.openid.conformance.sequence.AbstractConditionSequence;

/**
 * Authenticates the backchannel authentication request with a private_key_jwt assertion audienced at the
 * token endpoint, as OIDC Core 9 requires for private_key_jwt.
 * <p>
 * The upstream {@code AddPrivateKeyJWTClientAuthenticationToBackchannelRequest} cannot be used: its default
 * branch audiences the assertion at {@code server.backchannel_authentication_endpoint}, ignoring
 * {@code mtls_endpoint_aliases}. Brazil requires the request to be sent to the aliased endpoint, so the
 * assertion would name a host the request never reached and servers reject it as invalid_client. Its other
 * two branches are only reachable by claiming to be the second client.
 */
public class BrazilCibaPrivateKeyJwtClientAuthenticationSteps extends AbstractConditionSequence {

	@Override
	public void evaluate() {
		callAndStopOnFailure(CreateClientAuthenticationAssertionClaims.class);
		callAndStopOnFailure(SetClientAuthenticationAudTokenEndpointToBackchannelAuthenticationEndpoint.class, "CIBA-7.1");
		callAndStopOnFailure(SignClientAuthenticationAssertion.class);
		callAndStopOnFailure(AddClientAssertionToRequest.class);
	}
}
