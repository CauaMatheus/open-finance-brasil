package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToSetLoggedUserCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.setSweepingStartDateTime.EditRecurringPaymentsConsentBodyToSetSweepingStartDateTimeToNow;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;

public abstract class AbstractEnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModule extends AbstractEnrollmentsApiAutomaticPaymentsCoreTestModule {

	@Override
	protected void postAndValidateAutomaticPaymentsConsent() {
		callAndContinueOnFailure(EnsureEnrollmentStatusWasAuthorised.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToSetSweepingStartDateTimeToNow.class);
		super.postAndValidateAutomaticPaymentsConsent();
	}

	@Override
	protected Class<? extends Condition> editRecurringPaymentsConsentsCreditor() {
		return EditRecurringPaymentsConsentBodyToSetLoggedUserCreditor.class;
	}

	@Override
	protected void executeTestSteps() {
		if (isEnrollmentsFlowComplete) {
			postAndValidateConsentAuthorise();
			getConsentAfterConsentAuthorise();
		}
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post recurring-consents authorise - Expects 204", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected abstract Class<? extends Condition> getRecurringConsentsValidator();

	protected void getConsentAfterConsentAuthorise() {
		fetchConsentToCheckStatus("RJCT", new EnsurePaymentConsentStatusWasRejected());
		callAndStopOnFailure(EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto.class);
		callAndContinueOnFailure(getRecurringConsentsValidator(), Condition.ConditionResult.FAILURE);
	}
}
