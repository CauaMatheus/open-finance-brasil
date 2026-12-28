package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.client.AddSoftwareStatementToClientConfigurationRequest;
import net.openid.conformance.condition.client.CreateClientConfigurationRequestFromDynamicClientRegistrationResponse;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.sequence.AbstractConditionSequence;

/**
 * Re-fetches a fresh SSA from the Directory, attaches it to a client-configuration request, and
 * PUTs it (a DCM) so the target AS adopts whatever the software statement currently looks like.
 * Generic on purpose - doesn't care what changed at the Directory (a revoke, an addition, or
 * anything else); the caller is responsible for making that change beforehand.
 */
public class PerformDcmWithFreshSsaSteps extends AbstractConditionSequence {

	@Override
	public void evaluate() {
		call(exec().startBlock("Performing DCM with a freshly re-fetched SSA"));
		call(new CheckClientConfigurationEndpointResponseSteps(true));
		call(exec().mapKey("dynamic_registration_endpoint_response", "registration_client_endpoint_response"));
		callAndStopOnFailure(CreateClientConfigurationRequestFromDynamicClientRegistrationResponse.class);
		call(exec().unmapKey("dynamic_registration_endpoint_response"));
		callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		callAndStopOnFailure(AddSoftwareStatementToClientConfigurationRequest.class);
		call(new CheckClientConfigurationEndpointResponseSteps(false));
		call(exec().endBlock());
	}
}
