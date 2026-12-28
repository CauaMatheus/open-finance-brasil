package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CreateIdempotencyKey;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureResponseDoesNotHaveLinks;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureFidoChallengeIsEqualToPrevious;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractUserIdFromFidoRegistrationOptionsResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SaveFidoChallengeAsPrevious;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoRegistrationOptionsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasMaximoChallengesAtingido;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoRegistrationOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractEnrollmentsApiMaxChallengesTestModule extends AbstractEnrollmentsApiTestModule {

    @Override
    protected void executeTestSteps() {
        // First call to POST fido-registration-options - Expect 201
        postAndValidateFirstFidoRegistrationOptions();

        // Save the challenge for comparison
        callAndStopOnFailure(SaveFidoChallengeAsPrevious.class);

        // Second call to POST fido-registration-options with same idempotency key - Expect 201 and same challenge
        postAndValidateSecondFidoRegistrationOptionsWithSameIdempotencyKey();

        // Third call to POST fido-registration-options with different idempotency key - Expect 422 MAXIMO_CHALLENGES_ATINGIDO
        postAndValidateThirdFidoRegistrationOptionsWithDifferentIdempotencyKey();

        // Final GET enrollments to verify status is still AWAITING_ENROLLMENT
        getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasRejected(), "REJECTED");
    }

    protected void postAndValidateFirstFidoRegistrationOptions() {
        userAuthorisationCodeAccessToken();
        runInBlock("Post fido-registration-options - First call - Expects 201", () -> {
            call(createPostFidoRegistrationOptionsSteps());
        });
        runInBlock("Validate first fido-registration-options response", () -> {
            validateResourceResponse(postFidoRegistrationOptionsValidator());
            callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
            callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
            callAndStopOnFailure(ExtractUserIdFromFidoRegistrationOptionsResponse.class);
        });
    }

    protected void postAndValidateSecondFidoRegistrationOptionsWithSameIdempotencyKey() {
        userAuthorisationCodeAccessToken();
        runInBlock("Post fido-registration-options - Second call with same idempotency key - Expects 201", () -> {
            call(createPostFidoRegistrationOptionsStepsWithSameIdempotencyKey());
        });
        runInBlock("Validate second fido-registration-options response and challenge", () -> {
            validateResourceResponse(postFidoRegistrationOptionsValidator());
            callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
            callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
            callAndStopOnFailure(EnsureFidoChallengeIsEqualToPrevious.class);
        });
    }

    protected void postAndValidateThirdFidoRegistrationOptionsWithDifferentIdempotencyKey() {
        userAuthorisationCodeAccessToken();
        runInBlock("Post fido-registration-options - Third call with different idempotency key - Expects 422 MAXIMO_CHALLENGES_ATINGIDO", () -> {
            call(createPostFidoRegistrationOptionsStepsWithExpecting422());
        });
        runInBlock("Validate third fido-registration-options error response", () -> {
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
            validateResourceResponse(postFidoRegistrationOptionsValidator());
            env.mapKey(EnsureErrorResponseCodeFieldWasMaximoChallengesAtingido.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
            callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasMaximoChallengesAtingido.class, Condition.ConditionResult.FAILURE);
            env.unmapKey(EnsureErrorResponseCodeFieldWasMaximoChallengesAtingido.RESPONSE_ENV_KEY);
        });
    }

    protected ConditionSequence createPostFidoRegistrationOptionsStepsWithSameIdempotencyKey() {
        return new PostEnrollmentsResourceSteps(
            new PrepareToPostFidoRegistrationOptions(),
            CreateEnrollmentsFidoRegistrationOptionsRequestBody.class
        ).skip(CreateIdempotencyKey.class, "Using the same idempotency key as the previous call");
    }

	protected ConditionSequence createPostFidoRegistrationOptionsStepsWithExpecting422() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostFidoRegistrationOptions(),
			CreateEnrollmentsFidoRegistrationOptionsRequestBody.class,
			true
		);
	}

    protected PostEnrollmentsResourceSteps createPostFidoRegistrationOptionsSteps() {
        return new PostEnrollmentsResourceSteps(
            new PrepareToPostFidoRegistrationOptions(),
            CreateEnrollmentsFidoRegistrationOptionsRequestBody.class
        );
    }

    protected abstract Class<? extends Condition> postFidoRegistrationOptionsValidator();
}
