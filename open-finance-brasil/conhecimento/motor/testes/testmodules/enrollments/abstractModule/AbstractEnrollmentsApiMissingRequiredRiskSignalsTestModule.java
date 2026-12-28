package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateRiskSignalsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameFalhaRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditRiskSignalsRequestBodyToRemoveDeviceId;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentCancelledFromWas.EnsureEnrollmentCancelledFromWasDetentora;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;

public abstract class AbstractEnrollmentsApiMissingRequiredRiskSignalsTestModule extends AbstractEnrollmentsApiTestModule {

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToAddEnrollmentNameFalhaRiskSignals.class));
	}

	@Override
	protected void performAuthorizationFlow() {
		postAndValidateEnrollments();
		postAndValidateRiskSignals();
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasRejected(), "REJECTED");
		callAndStopOnFailure(EnsureEnrollmentCancelledFromWasDetentora.class);
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void postAndValidateRiskSignals() {
		runInBlock("Post risk-signals - Expects 422", () -> {
			call(createPostRiskSignalsSteps());
			call(exec().mapKey("endpoint_response", "resource_endpoint_response_full"));
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroNaoInformado.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureMatchingFAPIInteractionId.class, Condition.ConditionResult.FAILURE);
			call(exec().unmapKey("endpoint_response"));
		});
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostRiskSignalsSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(
			new PrepareToPostRiskSignals(),
			CreateRiskSignalsRequestBodyToRequestEntityClaims.class,
			true
		);
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditRiskSignalsRequestBodyToRemoveDeviceId.class));
		return steps;
	}

	@Override
	public void cleanup() {}

	@Override
	protected void executeTestSteps() {}

}
