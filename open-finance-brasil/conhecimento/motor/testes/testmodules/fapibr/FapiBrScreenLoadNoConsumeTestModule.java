package net.openid.conformance.openbanking_brasil.testmodules.fapibr;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CallAuthorizationEndpointConcurrentlyWithRequestUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.EnsureConcurrentAuthorizationRequestsDidNotConsumeRequestUri;

@PublishTestModule(
	testName = "fapi-br_screen-load-no-consume_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: reaching the authorization endpoint does not consume the request_uri",
	summary = """
		Validate that reaching the authorization endpoint without submitting credentials does not consume the request_uri, including when two requests arrive at the same time.

		[User Interaction] This test requires the tester to complete the journey normally, authenticating and authorising the Consent.

		- Validate the mTLS certificate
		- Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
		- Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
		- Expect a 200 response - Save the access_token
		- Call the POST consent endpoint resolved above
		- Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
		- Add the consentId to the authorization scope
		- Call the POST PAR endpoint sending a signed request object
		- Expect a 201 response - Validate the response and save the request_uri and the expires_in
		- Issue two concurrent GET requests to the authorization endpoint with the same request_uri, reproducing a preload racing the real request
		- Expect neither response to carry an invalid_request_uri error
		- Redirect the user to authorise the Consent sending the same request_uri
		- Validate the returned code and state
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Ensure the consent status is AUTHORISED
		- Call the POST token endpoint sending grant_type as authorization_code and the received code
		- Expect a 200 response - Validate that a valid access_token is returned, showing the concurrent pair did not consume the request_uri
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrScreenLoadNoConsumeTestModule extends AbstractFapiBrTestModule {

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		ensureCreatedConsentIsAwaitingAuthorisation();
		fetchConsentAndEnsureAwaitingAuthorisation();
	}

	@Override
	protected void performPARRedirectWithRequestUri() {
		checkRequestUriMinimumValidity();

		callAndStopOnFailure(BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint.class, "PAR-4");

		eventLog.startBlock("Two concurrent requests to the authorization endpoint - expecting the request_uri to survive");
		callAndStopOnFailure(CallAuthorizationEndpointConcurrentlyWithRequestUri.class);
		callAndContinueOnFailure(EnsureConcurrentAuthorizationRequestsDidNotConsumeRequestUri.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-23");
		eventLog.endBlock();

		performRedirect();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentAndEnsureAuthorised();
		super.performPostAuthorizationFlow();
	}
}
