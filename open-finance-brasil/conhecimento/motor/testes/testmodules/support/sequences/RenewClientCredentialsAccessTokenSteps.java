package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForAccessTokenValue;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.RememberAccessTokenMapping;
import net.openid.conformance.openbanking_brasil.testmodules.support.RestoreAccessTokenMapping;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.ConditionSequence;

public class RenewClientCredentialsAccessTokenSteps extends AbstractConditionSequence {

	private final Class<? extends ConditionSequence> clientAuthSequence;
	private final Class<? extends Condition> setScopeCondition;
	private final String targetTokenKey;

	public RenewClientCredentialsAccessTokenSteps(Class<? extends ConditionSequence> clientAuthSequence,
												  Class<? extends Condition> setScopeCondition,
												  String targetTokenKey) {
		this.clientAuthSequence = clientAuthSequence;
		this.setScopeCondition = setScopeCondition;
		this.targetTokenKey = targetTokenKey;
	}

	@Override
	public void evaluate() {
		call(exec().startBlock("Renew the client_credentials access token"));
		callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);
		callAndStopOnFailure(setScopeCondition);
		call(exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters")
			.mapKey("request_headers", "token_endpoint_request_headers"));
		call(sequence(clientAuthSequence));
		call(exec().unmapKey("request_form_parameters")
			.unmapKey("request_headers"));
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		callAndStopOnFailure(CheckForAccessTokenValue.class);
		callAndStopOnFailure(RememberAccessTokenMapping.class);
		call(exec().mapKey("access_token", targetTokenKey));
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		callAndStopOnFailure(RestoreAccessTokenMapping.class);
		call(exec().endBlock());
	}
}
