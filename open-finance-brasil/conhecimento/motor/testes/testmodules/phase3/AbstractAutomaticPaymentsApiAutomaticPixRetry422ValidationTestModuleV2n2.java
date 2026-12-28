package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixRetryEndpointTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CopyOriginalRecurringPaymentFieldsFromResponseToRequestBodyNoRecurringPaymentId;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateRecurringPaymentRetryBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateRecurringPaymentRetryBodyWithInvalidDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateRecurringPaymentRetryBodyWithoutEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.AbstractEditRecurringPaymentsBodyToSetDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToOneDayInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToYesterday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasDetalheTentativaInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.AbstractEnsureIsRetryAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.EnsureIsRetryAcceptedTrue;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.AbstractEnsurePaymentListDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereIsAtLeastOneRjctPaymentForBeforeToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.AbstractEnsureRecurringPaymentsRejectionReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentRejectionReasonCodeWasDetalheTentativaInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTest.AbstractSetConfigurationFieldsForRetryTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTestWithoutRefreshToken.setConfigurationFieldsForRetryTest.SetConfigurationFieldsForExtradayRetry422ValidationTestWithoutRefreshToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractAutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2 extends AbstractAutomaticPaymentsAutomaticPixRetryEndpointTestModule {

	private enum TestStep {
		MISSING_END_TO_END_ID,
		INVALID_DATE,
		INVALID_RETRY_ATTEMPT
	}

	private TestStep currentTestStep;

	@Override
	protected void performAuthorizationFlow() {
		createClientCredentialsToken();
		getAndValidateRecurringConsent();
		getAndValidateRecurringPaymentsList();
		// Test different 422 validation scenarios
		currentTestStep = TestStep.MISSING_END_TO_END_ID;
		postAndValidateRecurringPaymentRetry();
		currentTestStep = TestStep.INVALID_DATE;
		postAndValidateRecurringPaymentRetry();
		currentTestStep = TestStep.INVALID_RETRY_ATTEMPT;
		postAndValidateRecurringPaymentRetry();
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void generateRecurringPaymentRetryBody() {
		if (currentTestStep == TestStep.MISSING_END_TO_END_ID) {
			callAndStopOnFailure(GenerateRecurringPaymentRetryBodyWithoutEndToEndId.class);
		} else if (currentTestStep == TestStep.INVALID_DATE) {
			callAndStopOnFailure(GenerateRecurringPaymentRetryBodyWithInvalidDate.class);
		} else {
			callAndStopOnFailure(GenerateRecurringPaymentRetryBody.class);
		}
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return super.getPixPaymentSequence().replace(
			EnsureResourceResponseCodeWas201.class,
			condition(EnsureResourceResponseCodeWas422.class)
		);
	}

	@Override
	protected AbstractSetConfigurationFieldsForRetryTest getSetConfigurationFieldsForRetryTestCondition() {
		return new SetConfigurationFieldsForExtradayRetry422ValidationTestWithoutRefreshToken();
	}

	@Override
	protected AbstractEnsureIsRetryAccepted getEnsureIsRetryAcceptedCondition() {
		return new EnsureIsRetryAcceptedTrue();
	}

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereIsAtLeastOneRjctPaymentForBeforeToday();
	}

	@Override
	protected boolean shouldEnsurePaymentListDates() {
		return false;
	}

	@Override
	protected AbstractEnsureRecurringPaymentsRejectionReason rejectionReasonCondition() {
		return new EnsureRecurringPaymentRejectionReasonCodeWasDetalheTentativaInvalido();
	}

	@Override
	protected AbstractEditRecurringPaymentsBodyToSetDate setPaymentDateCondition() {
		if (currentTestStep == TestStep.INVALID_RETRY_ATTEMPT) {
			return new EditRecurringPaymentsBodyToSetDateToYesterday();
		} else {
			return new EditRecurringPaymentsBodyToSetDateToOneDayInTheFuture();
		}
	}

	@Override
	protected void validateResponse() {
		callAndStopOnFailure(postPaymentValidator(), Condition.ConditionResult.FAILURE);
		env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
		callAndContinueOnFailure(errorCodeCondition().getClass(), Condition.ConditionResult.FAILURE);
		env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
	}

	@Override
	protected AbstractEnsureErrorResponseCodeFieldWas errorCodeCondition() {
		if (currentTestStep == TestStep.MISSING_END_TO_END_ID) {
			return new EnsureErrorResponseCodeFieldWasParametroNaoInformado();
		} else if (currentTestStep == TestStep.INVALID_DATE) {
			return new EnsureErrorResponseCodeFieldWasParametroInvalido();
		} else {
			return new EnsureErrorResponseCodeFieldWasDetalheTentativaInvalido();
		}
	}

	@Override
	protected void validateFinalState() {}

	@Override
	protected AbstractEnsurePaymentListDates getEnsurePaymentListDatesCondition() {
		return null;
	}


	@Override
	protected void startPixPaymentsBlock() {
		String blockName;
		if (currentTestStep == TestStep.MISSING_END_TO_END_ID) {
			blockName = "Call POST /pix/recurring-payments/{originalRecurringPaymentId}/retry without endToEndId";
		} else if (currentTestStep == TestStep.INVALID_DATE) {
			blockName = "Call POST /pix/recurring-payments/{originalRecurringPaymentId}/retry with invalid date";
		} else {
			blockName = "Call POST /pix/recurring-payments/{originalRecurringPaymentId}/retry with invalid retry attempt";
		}

		eventLog.startBlock(currentClientString() + blockName);
	}

	@Override
	protected void requestProtectedResource() {
		startPixPaymentsBlock();
		ConditionSequence pixSequence = getPixPaymentSequence();
		call(pixSequence);
		eventLog.endBlock();
		eventLog.startBlock(currentClientString() + "Validate response");
		validateResponse();
		eventLog.endBlock();
	}

	@Override
	protected Class<? extends AbstractCondition> copyOriginalRecurringPaymentFieldsFromResponseToRequestBodyCondition() {
		return CopyOriginalRecurringPaymentFieldsFromResponseToRequestBodyNoRecurringPaymentId.class;
	}
}
