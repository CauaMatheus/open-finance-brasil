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
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixListOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "automatic-payments_api_sweeping-accounts-core_alphanumeric_cnpj_test-module_v2-2-1",
	displayName = "automatic-payments_api_sweeping-accounts-core_alphanumeric_cnpj_test-module_v2-2-1",
	summary = """
		Ensure a payment for sweeping accounts can be successfully authorized and executed. Afterwards, check that the consent is expired once the amount is reached. If a brazilCpf or brazilCnpj is informed in the config, these fields are used at both loggedUser/businessEntity and creditor; otherwise the institution must have an account registered with the CPF 99991111140. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call POST recurring-consents with sweeping accounts fields, the amount value as 600.00, not sending expirationDateTime, sending businessEntity.document.identification and creditors.cpfCnpj containing letters and numbers
		- Expect 201 - Validate response and ensure status is AWAITING_AUTHORISATION
		- Call GET recurring-consents
		- Expect 200 - Validate response, ensure status is AWAITING_AUTHORISATION and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
		- Redirect the user to authorize the consent
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 - Validate response, ensure status is AUTHORISED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
		- Call POST recurring-payments with the amount as 300.00 to the selected creditor, not sending ibgeTownCode, sending document.identification containing letters and numbers
		- Expect 201 - Validate response
		- Poll GET recurring-payments {recurringPaymentId} while status is RCVD, ACCP or ACPD
		- Call GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate response, ensure status is ACSC and verify document.identification contains letters and numbers
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 - Validate response, ensure status is AUTHORISED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
		- Repeat the payment process above with the amount as 300.00
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 - Validate response, ensure status is CONSUMED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter
		- Expect 200 - Validate response, both paymentIDs are retrieved with the correct status (ACSC) and verify document.identification contains letters and numbers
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
		"resource.creditorName",
		// Sweeping (Transferências Inteligentes) requires a same-ownership recipient, so it uses dedicated creditor
		// fields (read only by this module). The creditor account must belong to the same holder as the logged user,
		// and creditorSweepingCpfCnpj must equal the payer's business entity CNPJ.
		"resource.creditorAccountSweepingIspb",
		"resource.creditorAccountSweepingIssuer",
		"resource.creditorAccountSweepingNumber",
		"resource.creditorAccountSweepingAccountType",
		"resource.creditorAccountSweepingName",
		"resource.creditorSweepingCpfCnpj"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilOrganizationId",
	"consent.productType"
})
public class AutomaticPaymentsApiSweepingAccountsCoreAlphanumericCnpjTestModuleV2n2 extends AbstractAlphanumericCnpjAutomaticPaymentsSweepingTestModule {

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
	protected Class<? extends Condition> getPaymentsByConsentIdValidator() {
		return GetRecurringPaymentPixListOASValidatorV2n2.class;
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