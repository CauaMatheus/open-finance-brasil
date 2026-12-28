package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToIncrementDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.AddRecurringConsentIdToPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentsConsentsRejectionReasonWasContaNaoPermitePagamento;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasContaDebitoDivergenteConsentimentoVinculo;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;

public abstract class AbstractEnrollmentsApiDebtorAccountMismatchTestModule extends AbstractEnrollmentsApiAutomaticPaymentsCoreTestModule {

	@Override
	protected void postAndValidateFidoRegistrationOptions() {
		super.postAndValidateFidoRegistrationOptions();
		env.putObject("enrollments_token", env.getObject("old_access_token"));
	}

	@Override
	protected void createPostEnrollments() {
		call(createPostEnrollmentsSteps().replace(SetPaymentsScopeOnTokenEndpointRequest.class,
			condition(SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class)));
	}

	@Override
	protected void postAndValidateSignOptions() {
		env.putObject("access_token", env.getObject("enrollments_token"));
		super.postAndValidateSignOptions();
	}

	@Override
	protected void editConsentBody() {
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToIncrementDebtorAccount.class);
	}

	@Override
	protected void postAndValidateAutomaticPaymentsConsent() {
		super.postAndValidateAutomaticPaymentsConsent();
		fetchConsentToCheckStatus("AWAITING_AUTHORISATION", new EnsurePaymentConsentStatusWasAwaitingAuthorisation());
		env.putObject("consents_token", env.getObject("access_token"));
		validateGetConsentResponse();
		updateAutomaticPaymentsRequestBody();
	}

	protected void updateAutomaticPaymentsRequestBody() {
		callAndStopOnFailure(AddRecurringConsentIdToPaymentBody.class);
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post recurring-consents authorise - Expects 422 CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(postRecurringConsentsAuthoriseValidator(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			env.mapKey(EnsureErrorResponseCodeFieldWasContaDebitoDivergenteConsentimentoVinculo.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasContaDebitoDivergenteConsentimentoVinculo.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(EnsureErrorResponseCodeFieldWasContaDebitoDivergenteConsentimentoVinculo.RESPONSE_ENV_KEY);
		});
	}

	@Override
	protected void getRecurringConsentAfterConsentAuthorise() {
		fetchConsentToCheckStatus("REJECTED", new EnsureConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureRecurringPaymentsConsentsRejectionReasonWasContaNaoPermitePagamento.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void postAndValidateRecurringPayment() {}

	@Override
	protected void executeFurtherSteps() {}

	@Override
	protected void configureDictInfo() {}

	protected abstract Class<? extends Condition> postRecurringConsentsAuthoriseValidator();
}
