package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.payments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "payments_api_multiple-consents-conditional_alphanumeric_cnpj_test-module_v5",
	displayName = "payments_api_multiple-consents-conditional_alphanumeric_cnpj_test-module_v5",
	summary = """
		This test module must only be run by institutions that currently support multiple account consents; if the institution does not support this feature, the fields should be left blank and the test will return SKIPPED. Validates that payment reaches ACSC after multiple consents are granted. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Validate if user filled the multiple consents CNPJ field; if not, the entire test scenario must be SKIPPED
		- Set payload as business entity if the PJ CNPJ field was filled; otherwise set as personal
		- Create consent request body with MANU localInstrument and an explicit creditor account; no proxy and no debtor account are sent
		- Call POST Consents with localInstrument as MANU, sending businessEntity.document.identification containing letters and numbers
		- Expect 201 - Validate response and ensure businessEntity.document.identification contains letters and numbers
		- Redirect user to authorize - Expect successful authorization
		- Call GET Consents - Expect 200, verify status is PARTIALLY_ACCEPTED and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
		- Call POST Payments - Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
		- Poll GET Consents for 10 minutes while consent is PARTIALLY_ACCEPTED
		- Call GET Consents - Expect 200, verify status is AUTHORISED
		- Call POST Payment
		- Poll GET Payments while status is RCVD, ACCP or ACPD
		- Call GET Payments - Expected state: Accepted (ACSC) - Validate response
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
		"conditionalResources.brazilCpfJointAccount",
		"conditionalResources.brazilCnpjJointAccount"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"resource.paymentAmount",
	"consent.productType"
})
public class PaymentsApiMultipleConsentsConditionalAlphanumericCnpjTestModuleV5 extends AbstractPaymentsApiMultipleConsentsConditionalAlphanumericCnpjTestModule {

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> paymentInitiationErrorValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}
}