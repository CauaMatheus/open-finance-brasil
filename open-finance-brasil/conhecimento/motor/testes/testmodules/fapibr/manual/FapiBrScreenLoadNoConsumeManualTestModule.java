package net.openid.conformance.openbanking_brasil.testmodules.fapibr.manual;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.CheckCallbackReceivedBeforeRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ExtractAuthorizationEndpointResponseFromCallback;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fapi-br_screen-load-no-consume_manual_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: reaching the authorization endpoint does not consume the request_uri (manual)",
	summary = """
		Validate that reaching the authorization endpoint without submitting credentials does not consume the request_uri, including when the tester loads the authorization screen and leaves it.

		[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, let the screen load and do not log in. On the second opening, complete the journey normally, authenticating and authorising the Consent. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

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
		- Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
		- Validate the returned code and state
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Ensure the consent status is AUTHORISED
		- Call the POST token endpoint sending grant_type as authorization_code and the received code
		- Expect a 200 response - Validate that a valid access_token is returned, showing the first opening did not consume the request_uri
		- Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
		- Fail the test if the request_uri expires between the two openings
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrScreenLoadNoConsumeManualTestModule extends AbstractFapiBrManualTestModule {

	private static final String FIRST_OPENING_INSTRUCTION = "Open the authorization request through the 'Proceed with test' button, wait for the screen to load and do NOT log in.";
	private static final String SECOND_OPENING_INSTRUCTION = "Open the authorization request through the 'Proceed with test' button again, with the same request_uri, then complete the journey: authenticate and authorise the consent.";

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
		if (requestUriAlreadyExpired()) {
			failBecauseOutcomeNotObserved("The request_uri expired before the second opening, so consumption at screen load could not be isolated. Please repeat the test.");
			return;
		}
		if (!offerAuthUrlAndAwaitVisits(2, "the second opening", SECOND_OPENING_INSTRUCTION)) {
			return;
		}
		setStatus(Status.WAITING);
	}

	@Override
	protected void processCallback() {
		if (!shouldProcessCallback()) {
			return;
		}
		if (authUrlVisitCount() < 2) {
			failBecauseAuthorizationJourneyConcluded(
				"A response reached the client redirect URI before the two openings were registered through the suite interface",
				"A response from the authorization server reached the client redirect URI before the two openings were registered through the suite interface. " +
					"Either the authorization server ended the journey on an opening that should only load the authorization screen, " +
					"the journey was authorised or cancelled at a point where the test instructions require the tester to stop, " +
					"or the authorization URL was opened without the 'Proceed with test' button, so the behaviour under test could not be observed");
			return;
		}
		if (!callbackCarriesError()) {
			super.processCallback();
			return;
		}
		callAndStopOnFailure(ExtractAuthorizationEndpointResponseFromCallback.class);
		callAndStopOnFailure(CheckCallbackReceivedBeforeRequestUriExpiry.class);
		if (EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.requestUriWasRejectedWithinDeclaredValidity(env)) {
			eventLog.startBlock("The authorisation returned an error after openings that only loaded the authorization screen");
			callAndContinueOnFailure(EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-23");
			eventLog.endBlock();
			fireTestFinished();
			return;
		}
		if (EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.requestUriWasRejected(env)) {
			failBecauseOutcomeNotObserved("The invalid_request_uri error arrived only after the request_uri expiry, so it could not be attributed to the earlier openings. Please repeat the test.");
			return;
		}
		failBecauseAuthorizationJourneyConcluded(
			"The tester returned to the client with an error instead of completing the journey after the two screen loads",
			"The journey ended at the client redirect URI with an error other than invalid_request_uri instead of the expected authorization code. " +
				"The journey was not completed normally on the second opening, so the test could not show that the screen loads left the request_uri usable");
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentAndEnsureAuthorised();
		super.performPostAuthorizationFlow();
	}

}
