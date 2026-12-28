package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixUniquePaymentPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalFixedAmountWithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetUserDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.AbstractEnsureRecurringPaymentsRejectionReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentRejectionReasonCodeWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo50Cents;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.AbstractEnsurePaymentStatusWasX;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRjct;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-invalid-recurring-localInstrument_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-invalid-recurring-localInstrument_test-module_v2-2-1",
	summary = """
		Ensure that a scheduled recurring payment fails when using MANU as the localInstrument, since only AUTO is allowed when paymentReference is diferent of "zero"

		- Call the POST /recurring-consents endpoint with referenceStartDate as D+1, interval as SEMANAL and fixedAmount as 0.50 BRL
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect user to authorize consent
		- Call the GET /recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the POST /recurring-payments endpoint with amount as 0.50 BRL, date as D+2, paymentReference as "referenceStartDate/P1W", localInstrument as "MANU"
		- Expect 422, validate DETALHE_PAGAMENTO_INVALIDO or 201 with DETALHE_PAGAMENTO_INVALIDO in the rejectionReason present in the GET response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
public class AutomaticPaymentsApiAutomaticPixInvalidRecurringLocalInstrumentTestModuleV2n2 extends AbstractAutomaticPaymentsAutomaticPixUniquePaymentPathTestModule {

	@Override
	protected void editRecurringPaymentsBodyToSetDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture.class);
	}

	@Override
	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForSemanalPaymentV2n2.class);
	}

	@Override
	protected void editRecurringPaymentBodyToSetCreditorAccountCondition() {
		callAndStopOnFailure(EditRecurringPaymentBodyToSetUserDefinedCreditorAccount.class);
	}

	@Override
	protected boolean isHappyPath() {
		return false;
	}

	@Override
	protected boolean shouldFetchConsentToCheckStatus() {
		return false;
	}

	@Override
	protected AbstractEnsureErrorResponseCodeFieldWas errorResponseCodeFieldCondition() {
		return new EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido();
	}

	@Override
	protected AbstractEnsureRecurringPaymentsRejectionReason ensureRejectionReasonCondition() {
		return new EnsureRecurringPaymentRejectionReasonCodeWasDetalhePagamentoInvalido();
	}

	@Override
	protected AbstractEnsurePaymentStatusWasX finalPaymentStatusCondition() {
		return new EnsurePaymentStatusWasRjct();
	}

	@Override
	protected AbstractEnsurePaymentConsentStatusWas finalConsentStatusCondition() {
		return null;
	}

	@Override
	protected String finalConsentStatus() {
		return null;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalFixedAmountWithoutFirstPayment();
	}

	@Override
	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountTo50Cents();
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}
}
