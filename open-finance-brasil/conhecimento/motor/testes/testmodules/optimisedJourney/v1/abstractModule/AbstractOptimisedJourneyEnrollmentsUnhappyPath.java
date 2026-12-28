package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckMatchingCallbackParameters;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateStateInAuthorizationResponse;
import net.openid.conformance.condition.client.RejectAuthCodeInAuthorizationEndpointResponse;
import net.openid.conformance.condition.client.RejectStateInUrlQueryForHybridFlow;
import net.openid.conformance.condition.client.ValidateIssIfPresentInAuthorizationResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckAuthorizationEndpointHasError;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentInternalSecurityRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentCancelledFromWas.EnsureEnrollmentCancelledFromWasDetentora;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentRejectionReasonWas.EnsureEnrollmentRejectionReasonWasRejeitadoSegurancaInterna;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;

public abstract class AbstractOptimisedJourneyEnrollmentsUnhappyPath extends AbstractOptimisedJourneyEnrollmentsCoreTestModule {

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

	@Override
	protected void performPostAuthorizationFlow() {
		env.mapKey("access_token","consents_access_token");
		fetchConsentToCheckStatus( "REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureConsentInternalSecurityRevoked.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");
		userAuthorisationCodeAccessToken();
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasRejected(), "REJECTED");
		callAndContinueOnFailure(EnsureEnrollmentRejectionReasonWasRejeitadoSegurancaInterna.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");
		callAndContinueOnFailure(EnsureEnrollmentCancelledFromWasDetentora.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");
		fireTestFinished();
	}
}
