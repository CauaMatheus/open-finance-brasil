package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddAudToRequestObject;
import net.openid.conformance.condition.client.AddClientNotificationTokenToAuthorizationEndpointRequest;
import net.openid.conformance.condition.client.AddExpToRequestObject;
import net.openid.conformance.condition.client.AddHintToAuthorizationEndpointRequest;
import net.openid.conformance.condition.client.AddIatToRequestObject;
import net.openid.conformance.condition.client.AddIssToRequestObject;
import net.openid.conformance.condition.client.AddJtiToRequestObject;
import net.openid.conformance.condition.client.AddNbfToRequestObject;
import net.openid.conformance.condition.client.AddRequestToBackchannelAuthenticationEndpointRequest;
import net.openid.conformance.condition.client.AddScopeToAuthorizationEndpointRequest;
import net.openid.conformance.condition.client.CallBackchannelAuthenticationEndpoint;
import net.openid.conformance.condition.client.CheckBackchannelAuthenticationEndpointContentType;
import net.openid.conformance.condition.client.CheckBackchannelAuthenticationEndpointHttpStatus200;
import net.openid.conformance.condition.client.CheckIfBackchannelAuthenticationEndpointResponseError;
import net.openid.conformance.condition.client.ConvertAuthorizationEndpointRequestToRequestObject;
import net.openid.conformance.condition.client.CreateBackchannelAuthenticationEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyAuthorizationEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomClientNotificationToken;
import net.openid.conformance.condition.client.EnsureMinimumAuthenticationRequestIdEntropy;
import net.openid.conformance.condition.client.EnsureMinimumAuthenticationRequestIdLength;
import net.openid.conformance.condition.client.SetHintTypeToLoginHint;
import net.openid.conformance.condition.client.SetLoginHintToConsentId;
import net.openid.conformance.condition.client.SignRequestObject;
import net.openid.conformance.condition.client.ValidateAuthenticationRequestId;
import net.openid.conformance.condition.client.ValidateAuthenticationRequestIdExpiresIn;
import net.openid.conformance.condition.client.ValidateAuthenticationRequestIdInterval;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Supplier;

/**
 * Performs the Open Finance Brasil CIBA backchannel authorization request and validates its response.
 * <p>
 * The request is a signed request object, as the Brazil FAPI-CIBA profile requires: the scope, the
 * {@code login_hint} carrying the consent id and the {@code client_notification_token} are claims inside it.
 * No {@code binding_message} is sent - the consent id already carries the context.
 */
public class BrazilCibaBackchannelAuthorizationSteps extends AbstractConditionSequence {

	private static final String FORM_PARAMETERS_KEY = "backchannel_authentication_endpoint_request_form_parameters";
	private static final String HEADERS_KEY = "backchannel_authentication_endpoint_request_headers";

	private final Supplier<ConditionSequence> addClientAuthenticationToBackchannelRequest;

	public BrazilCibaBackchannelAuthorizationSteps(Supplier<ConditionSequence> addClientAuthenticationToBackchannelRequest) {
		this.addClientAuthenticationToBackchannelRequest = addClientAuthenticationToBackchannelRequest;
	}

	@Override
	public void evaluate() {
		callAndStopOnFailure(CreateEmptyAuthorizationEndpointRequest.class);

		callAndStopOnFailure(SetHintTypeToLoginHint.class);
		callAndStopOnFailure(SetLoginHintToConsentId.class);

		callAndStopOnFailure(AddScopeToAuthorizationEndpointRequest.class, "CIBA-7.1");
		callAndStopOnFailure(AddHintToAuthorizationEndpointRequest.class, "CIBA-7.1");
		callAndStopOnFailure(CreateRandomClientNotificationToken.class, "CIBA-7.1");
		callAndStopOnFailure(AddClientNotificationTokenToAuthorizationEndpointRequest.class, "CIBA-7.1");

		callAndStopOnFailure(ConvertAuthorizationEndpointRequestToRequestObject.class);
		callAndStopOnFailure(AddIatToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(AddExpToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(AddNbfToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(AddJtiToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(AddAudToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(AddIssToRequestObject.class, "CIBA-7.1.1");
		callAndStopOnFailure(SignRequestObject.class, "CIBA-7.1.1");

		callAndStopOnFailure(CreateBackchannelAuthenticationEndpointRequest.class, "CIBA-7.1");
		callAndStopOnFailure(AddRequestToBackchannelAuthenticationEndpointRequest.class);

		call(exec().mapKey("request_form_parameters", FORM_PARAMETERS_KEY)
			.mapKey("request_headers", HEADERS_KEY));
		call(addClientAuthenticationToBackchannelRequest.get());
		call(exec().unmapKey("request_form_parameters").unmapKey("request_headers"));

		callAndStopOnFailure(CallBackchannelAuthenticationEndpoint.class);

		callAndStopOnFailure(CheckBackchannelAuthenticationEndpointHttpStatus200.class, "CIBA-7.3");
		callAndStopOnFailure(CheckBackchannelAuthenticationEndpointContentType.class, "CIBA-7.3");
		callAndStopOnFailure(CheckIfBackchannelAuthenticationEndpointResponseError.class);
		callAndStopOnFailure(ValidateAuthenticationRequestId.class, "CIBA-7.3");
		callAndContinueOnFailure(EnsureMinimumAuthenticationRequestIdLength.class, Condition.ConditionResult.FAILURE, "CIBA-7.3");
		callAndContinueOnFailure(EnsureMinimumAuthenticationRequestIdEntropy.class, Condition.ConditionResult.FAILURE, "CIBA-7.3");
		callAndContinueOnFailure(ValidateAuthenticationRequestIdExpiresIn.class, Condition.ConditionResult.FAILURE, "CIBA-7.3");
		callAndContinueOnFailure(ValidateAuthenticationRequestIdInterval.class, Condition.ConditionResult.FAILURE, "CIBA-7.3");
	}
}
