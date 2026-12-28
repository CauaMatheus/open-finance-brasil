package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetUserDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "automatic-payments_api_multiple-consents-core_alphanumeric_cnpj_test-module_v2-2-1",
	displayName = "automatic-payments_api_multiple-consents-core_alphanumeric_cnpj_test-module_v2-2-1",
	summary = """
		Ensure that an account with multiple consents requires full authorization before payment execution, using a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). This test module must only be run by institutions that support multiple account consents; if not supported, leave the multiple-consents CPF/CNPJ fields blank and the test returns SKIPPED. The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the POST recurring-consents endpoint with sweeping account fields, using the Multiple Accounts CNPJ, sending businessEntity.document.identification and creditors/cpfCnpj containing letters and numbers
		- Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response, ensure status is PARTIALLY_ACCEPTED and verify businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
		- Call the POST recurring-payments endpoint sending document.identification containing letters and numbers
		- Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
		- Poll the GET recurring-consents endpoint while status is PARTIALLY_ACCEPTED
		- Call the GET recurring-consents endpoint - Expect 200, status AUTHORISED, verify businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
		- Call the POST recurring-payments endpoint sending document.identification containing letters and numbers
		- Expect 201 - Validate Response and ensure status is RCVD or PATC
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, PATC, ACCP or ACPD
		- Expect 200 - Validate Response and ensure status is ACSC
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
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
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"conditionalResources.brazilCpfJointAccount",
		"conditionalResources.brazilCnpjJointAccount"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"consent.productType"
})
public class AutomaticPaymentsApiMultipleConsentsCoreAlphanumericCnpjTestModuleV2n2 extends AbstractAlphanumericCnpjAutomaticPaymentsMultipleConsentsTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(AddManuLocalInstrument.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(EditRecurringPaymentBodyToSetUserDefinedCreditorAccount.class);
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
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
	protected Class<? extends Condition> paymentInitiationErrorValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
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