package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddScopeToTokenEndpointRequest;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.RemoveRecurringConsentScopeFromTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTokenEndpointResponseContainsNrpConsentsScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;

public abstract class AbstractEnrollmentsApiAutomaticPaymentsLimitsAfterEditionTestModuleV2n3 extends AbstractFvpEnrollmentsApiAutomaticPaymentSequenceTestModuleV2n3 {

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		validateExpectedTransactionLimit();
	}

	protected void validateExpectedTransactionLimit() {
		callAndContinueOnFailure(expectedTransactionLimitValidator(), Condition.ConditionResult.FAILURE);
	}

	protected abstract Class<? extends Condition> expectedTransactionLimitValidator();

	@Override
	protected void makeRefreshTokenCall() {
		userAuthorisationCodeAccessToken();
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens")
			.insertAfter(AddScopeToTokenEndpointRequest.class, condition(RemoveRecurringConsentScopeFromTokenEndpointRequest.class)));
		if (shouldValidateNrpConsentsScope()) {
			callAndContinueOnFailure(EnsureTokenEndpointResponseContainsNrpConsentsScope.class, Condition.ConditionResult.FAILURE);
		}
	}

	@Override
	protected void runRepeatSequence() {
		resetPollState();
		runInBlock(pollBlockLabel(), () ->
			repeatSequence(this::getRepeatSequence)
				.untilFalse("payment_proxy_check_for_reject")
				.trailingPause(30)
				.times(pollAttempts())
				.onTimeout(sequenceOf(
					condition(TestTimedOut.class),
					condition(ChuckWarning.class)))
				.run());
	}

	protected void resetPollState() {
	}

	protected abstract int pollAttempts();

	protected abstract String pollBlockLabel();

	protected void pollAndValidatePaymentOutcome() {
		makeRefreshTokenCall();
		runRepeatSequence();
		validateFinalState();
	}
}
