package net.openid.conformance.openbanking_brasil.testmodules.enrollments.webhook;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureResponseDoesNotHaveLinks;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureEnrollmentFieldsChanged;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFirstUriFromSSASoftwareOriginUris;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractUserIdFromFidoRegistrationOptionsResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SaveEnrollmentValuesBeforeDataChange;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ValidateEnrollmentDataChangedWebhooks;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoRegistrationOptionsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoRegistrationOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.testmodule.TestFailureException;

public abstract class AbstractEnrollmentsApiWebhookEventTypeTestModule extends AbstractEnrollmentsApiWebhookTestModule {

	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return getPostFidoRegistrationOptionsValidator();
	}

	@Override
	protected void getSsa() {
		super.getSsa();
		callAndStopOnFailure(ExtractFirstUriFromSSASoftwareOriginUris.class);
	}

	@Override
	protected void executeTestSteps() {
		postAndValidateFidoRegistrationOptions();
		postAndValidateFidoRegistration();
		getEnrollmentsAfterFidoRegistration();
		saveEnrollmentValuesBeforeDataChange();
		waitForWebhookResponse();
		validateEnrollmentDataChangedWebhooks();
		getAndValidateEnrollmentsAfterDataChange();
	}

	protected void postAndValidateFidoRegistrationOptions() {
		userAuthorisationCodeAccessToken();
		runInBlock("Post fido-registration-options - Expects 201", () -> {
			call(createPostFidoRegistrationOptionsSteps());
		});
		runInBlock("Validate fido-registration-options response", () -> {
			validateResourceResponse(postFidoRegistrationOptionsValidator());
			callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
			callAndStopOnFailure(ExtractUserIdFromFidoRegistrationOptionsResponse.class);
		});
	}

	protected PostEnrollmentsResourceSteps createPostFidoRegistrationOptionsSteps() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostFidoRegistrationOptions(),
			CreateEnrollmentsFidoRegistrationOptionsRequestBody.class
		);
	}

	protected void getEnrollmentsAfterFidoRegistration() {
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasAuthorised(), "AUTHORISED");
	}

	protected void saveEnrollmentValuesBeforeDataChange() {
		runInBlock("Save enrollment values before data change", () -> {
			callAndStopOnFailure(SaveEnrollmentValuesBeforeDataChange.class);
		});
	}

	@Override
	protected void waitForWebhookResponse() {
		long delaySeconds = 5;
		eventLog.startBlock(currentClientString() + "The test will now wait for the webhook to be received (up to 10 minutes)");
		for (int attempts = 0; attempts < 120; attempts++) { // 120 attempts × 5 seconds = 600 seconds = 10 minutes
			eventLog.log(getId(), "Waiting for webhook to be received at with an interval of " + delaySeconds + " seconds (attempt " + (attempts + 1) + "/120)");
			setStatus(Status.WAITING);
			try {
				Thread.sleep(delaySeconds * 1000);
			} catch (InterruptedException e) {
				throw new TestFailureException(getId(), "Thread.sleep threw exception: " + e.getMessage());
			}
			setStatus(Status.RUNNING);

			// Check if webhook was received and terminate early if so
			JsonObject webhooksReceived = env.getObject("webhooks_received_enrollment");
			if (webhooksReceived != null) {
				JsonArray webhooks = webhooksReceived.getAsJsonArray("webhooks");
				if (webhooks.size() > 0) {
					eventLog.log(getId(), "Webhook received! Terminating wait early after " + (attempts + 1) + " attempts");
					break;
				}
			}
		}
		eventLog.endBlock();
	}

	protected void validateEnrollmentDataChangedWebhooks() {
		callAndContinueOnFailure(validateWebhookRequest(), Condition.ConditionResult.FAILURE);
		env.putBoolean("enrollment_webhook_received", false);
		callAndStopOnFailure(ValidateEnrollmentDataChangedWebhooks.class);
	}

	protected abstract Class<? extends Condition> validateWebhookRequest();

	protected void getAndValidateEnrollmentsAfterDataChange() {
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasAuthorised(), "AUTHORISED");
		runInBlock("Validate enrollment fields have changed", () -> {
			callAndStopOnFailure(EnsureEnrollmentFieldsChanged.class);
		});
	}

	@Override
	protected Class<? extends Condition> prepareReason() {
		return null;
	}

	protected abstract Class<? extends Condition> getPostFidoRegistrationOptionsValidator();
}
