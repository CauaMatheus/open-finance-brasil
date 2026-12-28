package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckMatchingCallbackParameters;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateStateInAuthorizationResponse;
import net.openid.conformance.condition.client.RejectAuthCodeInAuthorizationEndpointResponse;
import net.openid.conformance.condition.client.RejectStateInUrlQueryForHybridFlow;
import net.openid.conformance.condition.client.ValidateIssIfPresentInAuthorizationResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckAuthorizationEndpointHasError;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentCancelledFromWas.EnsureEnrollmentCancelledFromWasDetentora;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentRejectionReasonWas.EnsureEnrollmentRejectionReasonWasRejeitadoTitularidadeDivergente;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasRejected;

public abstract class AbstractEnrollmentsApiRejectedHolderMismatchTestModule extends AbstractEnrollmentsApiTestModule {

	@Override
	protected void executeTestSteps() {}

	@Override
	protected void checkStatusAfterAuthorization() {
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasRejected(), "REJECTED");
	}

	@Override
	protected void performPostAuthorizationFlow() {
		runInBlock("Ensure status is REJECTED, and ensure cancelledFrom as DETENTORA, and ensure rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE", () -> {
			checkStatusAfterAuthorization();
			callAndContinueOnFailure(EnsureEnrollmentCancelledFromWasDetentora.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureEnrollmentRejectionReasonWasRejeitadoTitularidadeDivergente.class, Condition.ConditionResult.FAILURE);
		});
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void onAuthorizationCallbackResponse() {
		callAndContinueOnFailure(CheckMatchingCallbackParameters.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(RejectStateInUrlQueryForHybridFlow.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");
		callAndStopOnFailure(ValidateStateInAuthorizationResponse.class, "OIDCC-3.2.2.5", "JARM-4.4-2");
		callAndContinueOnFailure(ValidateIssIfPresentInAuthorizationResponse.class, Condition.ConditionResult.WARNING, "OAuth2-iss-2");
		callAndStopOnFailure(CheckAuthorizationEndpointHasError.class);
		callAndStopOnFailure(RejectAuthCodeInAuthorizationEndpointResponse.class);
		performPostAuthorizationFlow();
	}
}
