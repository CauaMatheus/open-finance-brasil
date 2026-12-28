package net.openid.conformance.openbanking_brasil.testmodules.fapibr.manual;

import com.google.common.base.Strings;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.fapibr.AbstractFapiBrTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.AuthorizationJourneyConcludedBeforeExpectedOpening;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.CheckCallbackReceivedBeforeRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.CheckCurrentTimeAgainstRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ComputeTesterOpeningWindowSeconds;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ExtractConsentStatusFromConsentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.ManualTestOutcomeCouldNotBeObserved;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual.RecordRequestUriExpiryTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.FapiBrFetchConsentSteps;
import net.openid.conformance.testmodule.TestFailureException;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

public abstract class AbstractFapiBrManualTestModule extends AbstractFapiBrTestModule {

	protected static final long VISIT_POLL_INTERVAL_MILLIS = 2000;

	private volatile boolean testConcluded;

	@Override
	public void fireTestFinished() {
		testConcluded = true;
		super.fireTestFinished();
	}

	protected void recordRequestUriTimings() {
		callAndStopOnFailure(RecordRequestUriExpiryTime.class);
		callAndStopOnFailure(ComputeTesterOpeningWindowSeconds.class);
	}

	protected void buildRedirectToAuthorizationEndpoint() {
		callAndStopOnFailure(BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint.class, "PAR-4");
	}

	protected int authUrlVisitCount() {
		return Collections.frequency(getBrowser().getVisited(), env.getString("redirect_to_authorization_endpoint"));
	}

	protected boolean offerAuthUrlAndAwaitVisits(int requiredVisits, String openingLabel, String instruction) {
		String authUrl = env.getString("redirect_to_authorization_endpoint");
		long windowSeconds = env.getLong(ComputeTesterOpeningWindowSeconds.WINDOW_KEY);
		eventLog.startBlock(instruction);
		eventLog.log(getName(), args(
			"msg", "Offering the authorization request to the tester. The opening only counts when performed through the 'Proceed with test' button, which registers the visit with the suite.",
			"redirect_to", authUrl,
			"tester_window_seconds", windowSeconds,
			"http", "redirect"));
		redirect(authUrl);
		long deadline = System.currentTimeMillis() + windowSeconds * 1000L;
		while (System.currentTimeMillis() < deadline) {
			setStatus(Status.WAITING);
			sleepThroughPollInterval();
			setStatus(Status.RUNNING);
			if (testConcluded) {
				eventLog.endBlock();
				setStatus(Status.WAITING);
				return false;
			}
			if (authUrlVisitCount() >= requiredVisits) {
				eventLog.log(getName(), args("msg", "The tester registered the opening through the suite interface."));
				eventLog.endBlock();
				return true;
			}
		}
		eventLog.endBlock();
		failBecauseOutcomeNotObserved("The tester did not perform " + openingLabel + " within the window announced for this step. Please repeat the test.");
		return false;
	}

	protected boolean awaitReleaseInstant(long releaseTimeMillis) {
		while (System.currentTimeMillis() < releaseTimeMillis) {
			setStatus(Status.WAITING);
			sleepThroughPollInterval();
			setStatus(Status.RUNNING);
			if (testConcluded) {
				setStatus(Status.WAITING);
				return false;
			}
		}
		return true;
	}

	protected void handOffAndExpectCallbackWithin(long windowSeconds, Runnable onCallbackMissing) {
		getTestExecutionManager().scheduleInBackground(() -> {
			if (getStatus().equals(Status.WAITING) && !testConcluded) {
				setStatus(Status.RUNNING);
				if (testConcluded) {
					setStatus(Status.WAITING);
				} else {
					onCallbackMissing.run();
				}
			}
			return "done";
		}, windowSeconds, TimeUnit.SECONDS);
		setStatus(Status.WAITING);
	}

	protected boolean shouldProcessCallback() {
		if (testConcluded) {
			setStatus(Status.WAITING);
			return false;
		}
		if (callbackBelongsToAnotherAuthorizationRequest()) {
			ignoreCallbackFromAnotherAuthorizationRequest();
			return false;
		}
		env.putLong(CheckCallbackReceivedBeforeRequestUriExpiry.CALLBACK_TIME_KEY, System.currentTimeMillis());
		return true;
	}

	protected boolean requestUriAlreadyExpired() {
		callAndStopOnFailure(CheckCurrentTimeAgainstRequestUriExpiry.class);
		return CheckCurrentTimeAgainstRequestUriExpiry.requestUriExpired(env);
	}

	protected void fetchConsentAndExtractStatus() {
		eventLog.startBlock("Fetching the consent to read its current status");
		call(new FapiBrFetchConsentSteps(brazilPayments.isTrue()));
		callAndStopOnFailure(ExtractConsentStatusFromConsentResponse.class);
		eventLog.endBlock();
	}

	protected void failBecauseOutcomeNotObserved(String msg) {
		env.putString(ManualTestOutcomeCouldNotBeObserved.OBSERVATION_KEY, msg);
		callAndContinueOnFailure(ManualTestOutcomeCouldNotBeObserved.class, Condition.ConditionResult.FAILURE);
		fireTestFinished();
	}

	protected void failBecauseAuthorizationJourneyConcluded(String blockMsg, String detail) {
		eventLog.startBlock(blockMsg);
		env.putString(AuthorizationJourneyConcludedBeforeExpectedOpening.DETAIL_KEY, detail);
		callAndContinueOnFailure(AuthorizationJourneyConcludedBeforeExpectedOpening.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
		fireTestFinished();
	}

	protected boolean callbackCarriesError() {
		return !Strings.isNullOrEmpty(env.getString("callback_params", "error"))
			|| !Strings.isNullOrEmpty(env.getString("callback_query_params", "error"));
	}

	private boolean callbackBelongsToAnotherAuthorizationRequest() {
		String expectedState = env.getString("state");
		String callbackState = callbackStateValue();
		return !Strings.isNullOrEmpty(expectedState)
			&& !Strings.isNullOrEmpty(callbackState)
			&& !expectedState.equals(callbackState);
	}

	private void ignoreCallbackFromAnotherAuthorizationRequest() {
		eventLog.log(getName(), args(
			"msg", "The response that reached the client redirect URI carries a state that does not belong to the authorization request of this test, so it most likely comes from a journey of another test left open in the browser. The response is ignored and the test keeps waiting.",
			"expected_state", env.getString("state"),
			"received_state", callbackStateValue()));
		setStatus(Status.WAITING);
	}

	private String callbackStateValue() {
		String state = env.getString("callback_params", "state");
		if (Strings.isNullOrEmpty(state)) {
			state = env.getString("callback_query_params", "state");
		}
		return state;
	}

	private void sleepThroughPollInterval() {
		try {
			Thread.sleep(VISIT_POLL_INTERVAL_MILLIS);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new TestFailureException(getId(), "The test was interrupted while waiting for the tester to act");
		}
	}

}
