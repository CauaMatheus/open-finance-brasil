package net.openid.conformance.openbanking_brasil.testmodules.fapibr.manual;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.EnsureInvalidRequestUriError;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.CheckCallbackReceivedBeforeRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.EnsureAuthorizationCallbackWasReceived;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ExtractAuthorizationEndpointResponseFromCallback;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ExtractConsentStatusFromConsentResponse;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fapi-br_consumption-at-authentication_manual_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: the request_uri is consumed at authentication (manual)",
	summary = """
		Validate that the request_uri is consumed from the submission of the user credentials, so a new authorization request with the same request_uri is rejected, even when the user did not authorise the consent.

		[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, authenticate and stop on the consent screen, without clicking authorise or cancel. On the second opening, only open the link, and only after you have authenticated and reached the consent screen. The Authorization Server has to return an error to the client. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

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
		- Redirect the tester to the authorization endpoint sending the request_uri, and wait for the first opening
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Ensure the consent status is still AWAITING_AUTHORISATION, confirming the journey was not concluded so the rejection can be attributed to the authentication
		- Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
		- Expect an invalid_request_uri error at the client redirect URI within 30 seconds, showing the credential submission consumed the request_uri and no new journey can start with it
		- Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
		- Fail the test if no response reaches the client redirect URI within 30 seconds, reporting that this run cannot tell a server that failed to reject from a tester who opened the link before authenticating
		- Fail the test if the second opening happens after expires_in has elapsed, since an expired request_uri cannot be told apart from a consumed one
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrConsumptionAtAuthenticationManualTestModule extends AbstractFapiBrManualTestModule {

	public static final long CALLBACK_WINDOW_SECONDS = 30;
	public static final long AUTHENTICATION_SETTLE_SECONDS = 10;

	private static final String FIRST_OPENING_INSTRUCTION = "Open the authorization request through the 'Proceed with test' button, authenticate successfully, then wait on the consent screen without clicking authorise or cancel.";
	private static final String SECOND_OPENING_INSTRUCTION = "Open the authorization request through the 'Proceed with test' button again, with the same request_uri. Only do this after you have authenticated and reached the consent screen. You should be returned to the client with an error.";

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		ensureCreatedConsentIsAwaitingAuthorisation();
		fetchConsentAndEnsureAwaitingAuthorisation();
	}

	@Override
	protected void performPARRedirectWithRequestUri() {
		recordRequestUriTimings();
		checkRequestUriMinimumValidity();
		buildRedirectToAuthorizationEndpoint();
		if (!offerAuthUrlAndAwaitVisits(1, "the first opening", FIRST_OPENING_INSTRUCTION)) {
			return;
		}
		eventLog.log(getName(), args("msg", "Waiting ten seconds after the first opening so the credential submission settles before the consent status is read."));
		if (!awaitReleaseInstant(System.currentTimeMillis() + AUTHENTICATION_SETTLE_SECONDS * 1000L)) {
			return;
		}
		fetchConsentAndExtractStatus();
		if (!"AWAITING_AUTHORISATION".equals(env.getString(ExtractConsentStatusFromConsentResponse.CONSENT_STATUS_KEY))) {
			failBecauseAuthorizationJourneyConcluded(
				"The consent was no longer awaiting authorisation after the first opening - the tester concluded or cancelled the consent instead of stopping on the consent screen",
				"The consent was no longer awaiting authorisation when its status was read after the first opening. " +
					"The test instructions require the tester to authenticate and stop on the consent screen without authorising or cancelling, " +
					"so the rejection of the reused request_uri could no longer be attributed to the consumption at authentication");
			return;
		}
		if (requestUriAlreadyExpired()) {
			failBecauseOutcomeNotObserved("The request_uri expired during the wait after the first opening, so the reuse at authentication could not be tested. Please repeat the test.");
			return;
		}
		if (!offerAuthUrlAndAwaitVisits(2, "the second opening", SECOND_OPENING_INSTRUCTION)) {
			return;
		}
		handOffAndExpectCallbackWithin(CALLBACK_WINDOW_SECONDS, this::concludeOnMissingCallback);
	}

	private void concludeOnMissingCallback() {
		eventLog.startBlock("No response reached the client redirect URI after the second opening of the consumed request_uri");
		callAndContinueOnFailure(EnsureAuthorizationCallbackWasReceived.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-23");
		eventLog.endBlock();
		fireTestFinished();
	}

	@Override
	protected void processCallback() {
		if (!shouldProcessCallback()) {
			return;
		}
		if (authUrlVisitCount() < 2) {
			failBecauseAuthorizationJourneyConcluded(
				"A response reached the client redirect URI before the second opening was registered through the suite interface",
				"A response from the authorization server reached the client redirect URI before the second opening was registered through the suite interface. " +
					"Either the authorization server ended the journey at the first opening, " +
					"the consent was authorised or cancelled where the test instructions require the tester to stop on the consent screen, " +
					"or the authorization URL was opened without the 'Proceed with test' button, so the rejection of the reused request_uri could not be observed");
			return;
		}
		callAndStopOnFailure(ExtractAuthorizationEndpointResponseFromCallback.class);
		callAndStopOnFailure(CheckCallbackReceivedBeforeRequestUriExpiry.class);
		if (CheckCallbackReceivedBeforeRequestUriExpiry.callbackReceivedBeforeExpiry(env)) {
			eventLog.startBlock("Reusing the request_uri after the tester authenticated - expecting it to be rejected");
			callAndContinueOnFailure(EnsureInvalidRequestUriError.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-23");
			eventLog.endBlock();
			fireTestFinished();
			return;
		}
		failBecauseOutcomeNotObserved("The second opening arrived after the request_uri had expired, so a rejection could not be told apart from an expiry. Please repeat the test.");
	}

}
