package net.openid.conformance.openbanking_brasil.testmodules.fapibr;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint;
import net.openid.conformance.condition.client.EnsureInvalidRequestUriError;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CallAuthorizationEndpointWithRequestUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.WaitForTheTesterToAuthenticate;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fapi-br_consumption-at-authentication_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: the request_uri is consumed at authentication",
	summary = """
		Validate that the request_uri is consumed from the submission of the user credentials, so a new authorization request with the same request_uri is rejected, even when the user did not authorise the consent.

		[User Interaction] This test requires the tester to open the authorization link and authenticate successfully within the stated time, then wait on the consent screen without clicking authorise or cancel.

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
		- Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
		- Offer the authorization URL with the request_uri and redirect the tester, who has 90 seconds, for this test purpose, to authenticate successfully and then wait on the consent screen without clicking authorise or cancel
		- After the 90 seconds, call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Ensure the consent status is still AWAITING_AUTHORISATION, confirming the authorisation was not concluded so the rejection is attributable to the authentication
		- The suite issues a new authorization request to the authorization endpoint with the same request_uri
		- Expect the response to carry an invalid_request_uri error, showing the credential submission consumed the request_uri and no new journey can start with it
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrConsumptionAtAuthenticationTestModule extends AbstractFapiBrTestModule {

	private static final String UNEXPECTED_CALLBACK_MESSAGE =
		"A callback was received although the tester was asked only to authenticate. The consent status check decides whether the journey was concluded.";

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

		performRedirect();
		setStatus(Status.RUNNING);

		eventLog.startBlock("Waiting for the tester to authenticate without authorising the consent");
		callAndStopOnFailure(WaitForTheTesterToAuthenticate.class);
		eventLog.endBlock();

		fetchConsentAndEnsureAwaitingAuthorisation();

		eventLog.startBlock("Reusing the request_uri after the tester authenticated - expecting it to be rejected");
		callAndStopOnFailure(CallAuthorizationEndpointWithRequestUri.class);
		callAndContinueOnFailure(EnsureInvalidRequestUriError.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-23");
		eventLog.endBlock();

		fireTestFinished();
	}

	@Override
	protected void processCallback() {
		eventLog.log(getName(), args("msg", UNEXPECTED_CALLBACK_MESSAGE,
			"callback_query_params", env.getObject("callback_query_params")));

		setStatus(Status.WAITING);
	}
}
