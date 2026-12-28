package net.openid.conformance.openbanking_brasil.testmodules.fapibr.manual;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.EnsureInvalidRequestUriError;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CheckPARResponseExpiresInIsNotLongerThan600Seconds;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.BeforeExpiryOpeningReturnedWithoutError;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.CheckCallbackReceivedBeforeRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ComputeSecondsUntilAfterExpiryOpeningRelease;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ComputeSecondsUntilLastHalfOfRequestUriValidity;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ExtractAuthorizationEndpointResponseFromCallback;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fapi-br_expired-request-uri_manual_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: request_uri expiry boundary (manual)",
	summary = """
		Validate that the request_uri is still accepted within the validity period the Authorization Server declared and is rejected after it, showing the declared expires_in is honoured at both ends.

		[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, let the screen load and do not log in, leave it as it is. On the second opening, which the suite only offers after announcing that the request_uri expired, only open the link. The Authorization Server has to return an error to the client. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

		This test takes several minutes, as the suite waits out the request_uri lifetime the Authorization Server declared.

		- Validate the mTLS certificate
		- Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
		- Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
		- Expect a 200 response - Save the access_token
		- Call the POST consent endpoint resolved above
		- Expect a 201 response - Validate the response and save the consentId
		- Add the consentId to the authorization scope
		- Call the POST PAR endpoint sending a signed request object
		- Expect a 201 response - Validate the response and save the request_uri and the expires_in
		- Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
		- For this test purpose, fail the test if expires_in is longer than 600 seconds, reporting the value read
		- Wait until half of the declared expires_in has elapsed
		- Redirect the tester to the authorization endpoint sending the request_uri, and wait for the first opening
		- Expect no invalid_request_uri error at the client redirect URI, showing the request_uri was still accepted at the moment the tester opened it
		- Wait until expires_in has elapsed, and for at least 60 seconds after the first opening, so a late rejection can still be read against the declared validity
		- Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
		- Expect an invalid_request_uri error at the client redirect URI within 60 seconds, showing the request_uri stopped being valid when the Authorization Server said it would
		- Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
		- Fail the test if the first opening is registered after expires_in has already elapsed
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrExpiredRequestUriManualTestModule extends AbstractFapiBrManualTestModule {

	public static final long REJECTION_CALLBACK_WINDOW_SECONDS = 60;

	private static final String BEFORE_EXPIRY_INSTRUCTION = "Open the authorization request through the 'Proceed with test' button while the request_uri is still valid. Wait for the screen to load and do NOT log in or act on it.";
	private static final String AFTER_EXPIRY_INSTRUCTION = "The request_uri has expired. Open the authorization request through the 'Proceed with test' button again, with the same request_uri. You should be returned to the client with an error.";

	@Override
	protected void performPARRedirectWithRequestUri() {
		recordRequestUriTimings();
		checkRequestUriMinimumValidity();
		callAndStopOnFailure(CheckPARResponseExpiresInIsNotLongerThan600Seconds.class);
		buildRedirectToAuthorizationEndpoint();
		eventLog.startBlock("Waiting until the request_uri enters the last half of its declared validity");
		callAndStopOnFailure(ComputeSecondsUntilLastHalfOfRequestUriValidity.class);
		long lastHalfReleaseMillis = System.currentTimeMillis() + env.getLong(ComputeSecondsUntilLastHalfOfRequestUriValidity.SECONDS_KEY) * 1000L;
		eventLog.endBlock();
		if (!awaitReleaseInstant(lastHalfReleaseMillis)) {
			return;
		}
		if (!offerAuthUrlAndAwaitVisits(1, "the before-expiry opening", BEFORE_EXPIRY_INSTRUCTION)) {
			return;
		}
		env.putLong(ComputeSecondsUntilAfterExpiryOpeningRelease.BEFORE_EXPIRY_OPENING_TIME_KEY, System.currentTimeMillis());
		if (requestUriAlreadyExpired()) {
			failBecauseOutcomeNotObserved("The before-expiry opening was registered after the request_uri had already expired, so acceptance within the declared validity could not be observed. Please repeat the test.");
			return;
		}
		callAndStopOnFailure(ComputeSecondsUntilAfterExpiryOpeningRelease.class);
		long releaseTimeMillis = System.currentTimeMillis() + env.getLong(ComputeSecondsUntilAfterExpiryOpeningRelease.SECONDS_KEY) * 1000L;
		eventLog.log(getName(), args("msg", "Waiting until the later of the request_uri expiry and sixty seconds after the before-expiry opening. Leave the authorization screen as it is. A rejection reaching the client redirect URI during this wait is read against the declared validity."));
		if (!awaitReleaseInstant(releaseTimeMillis)) {
			return;
		}
		eventLog.log(getName(), args("msg", "The request_uri expiry wait has elapsed and no rejection within the declared validity was received, so the before-expiry opening stands accepted. Offering the after-expiry opening to the tester."));
		if (!offerAuthUrlAndAwaitVisits(2, "the after-expiry opening", AFTER_EXPIRY_INSTRUCTION)) {
			return;
		}
		handOffAndExpectCallbackWithin(REJECTION_CALLBACK_WINDOW_SECONDS, () ->
			failBecauseOutcomeNotObserved("No response from the authorization server reached the client redirect URI within the sixty second window after the after-expiry opening. Please repeat the test."));
	}

	@Override
	protected void processCallback() {
		if (!shouldProcessCallback()) {
			return;
		}
		int openings = authUrlVisitCount();
		if (openings == 0) {
			failBecauseOutcomeNotObserved("A response from the authorization server reached the client redirect URI before the first opening was offered to the tester, so it could not be read against the declared request_uri validity. Please repeat the test.");
			return;
		}
		if (openings >= 2) {
			processAfterExpiryOpeningCallback();
			return;
		}
		processBeforeExpiryOpeningCallback();
	}

	private void processAfterExpiryOpeningCallback() {
		callAndStopOnFailure(ExtractAuthorizationEndpointResponseFromCallback.class);
		callAndStopOnFailure(CheckCallbackReceivedBeforeRequestUriExpiry.class);
		eventLog.startBlock("Reading the opening performed after the request_uri expiry - expecting an invalid_request_uri rejection");
		callAndContinueOnFailure(EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
		callAndContinueOnFailure(EnsureInvalidRequestUriError.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
		eventLog.endBlock();
		fireTestFinished();
	}

	private void processBeforeExpiryOpeningCallback() {
		if (!callbackCarriesError()) {
			eventLog.startBlock("The before-expiry opening returned to the client redirect URI without an error");
			callAndContinueOnFailure(BeforeExpiryOpeningReturnedWithoutError.class, Condition.ConditionResult.FAILURE);
			eventLog.endBlock();
			fireTestFinished();
			return;
		}
		callAndStopOnFailure(ExtractAuthorizationEndpointResponseFromCallback.class);
		callAndStopOnFailure(CheckCallbackReceivedBeforeRequestUriExpiry.class);
		if (EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.requestUriWasRejectedWithinDeclaredValidity(env)) {
			callAndContinueOnFailure(EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
			fireTestFinished();
			return;
		}
		if (!EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.requestUriWasRejected(env)) {
			failBecauseAuthorizationJourneyConcluded(
				"The before-expiry opening returned an error other than invalid_request_uri - the tester acted on the screen instead of leaving it",
				"The before-expiry opening returned to the client redirect URI with an error other than invalid_request_uri. " +
					"The authorization journey was concluded instead of being left parked on the authorization screen, " +
					"so the acceptance of the request_uri within its declared validity could not be read from this response");
			return;
		}
		callAndContinueOnFailure(EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
		eventLog.log(getName(), args("msg", "The invalid_request_uri error for the before-expiry opening arrived only after the declared expiry, so the before-expiry check keeps no verdict and the test proceeds to the after-expiry opening."));
		setStatus(Status.WAITING);
	}

}
