package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientConfigurationAccessTokenFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientConfigurationAccessTokenFromClientConfigurationEndpointIsNotRotated;
import net.openid.conformance.condition.client.CheckClientConfigurationUriFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientIdFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentType;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentTypeHttpStatus200;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckRedirectUrisFromClientConfigurationEndpointMatchRequest;
import net.openid.conformance.sequence.AbstractConditionSequence;

/**
 * Calls the client-configuration endpoint and runs the standard set of response checks, either as
 * a GET (fetching the client's current details) or a PUT (a DCM, using whatever request body the
 * caller already built via CreateClientConfigurationRequestFromDynamicClientRegistrationResponse
 * + friends). Extracted from AbstractFAPI1AdvancedFinalBrazilDCR's getClientDetails()/
 * callRegistrationEndpoint() checks, which were near-identical except for GET vs PUT specifics.
 */
public class CheckClientConfigurationEndpointResponseSteps extends AbstractConditionSequence {

	private final boolean isGet;

	public CheckClientConfigurationEndpointResponseSteps(boolean isGet) {
		this.isGet = isGet;
	}

	@Override
	public void evaluate() {
		if (isGet) {
			call(exec().removeObject("registration_client_endpoint_request_body")); // so a 'GET' is made
			callAndStopOnFailure(CallClientConfigurationEndpoint.class, "OIDCD-4.2");
		} else {
			callAndStopOnFailure(CallClientConfigurationEndpoint.class);
		}
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentTypeHttpStatus200.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentType.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckClientIdFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckRedirectUrisFromClientConfigurationEndpointMatchRequest.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckClientConfigurationUriFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		if (isGet) {
			// as per v2 security profile
			callAndContinueOnFailure(CheckClientConfigurationAccessTokenFromClientConfigurationEndpointIsNotRotated.class, Condition.ConditionResult.FAILURE, "RFC7592-3", "BrazilOBDCR--6.1-7");
		} else {
			callAndContinueOnFailure(CheckClientConfigurationAccessTokenFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		}
	}
}
