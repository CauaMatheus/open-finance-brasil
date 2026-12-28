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
	testName = "payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5",
	displayName = "payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5",
	summary = """
		Ensure that consent for daily recurring payments can be obtained and that the payment is scheduled successfully. The logged-in user can be PF or PJ; if PJ, the conformance engine must validate that the businessEntity contains a CNPJ with both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		- Call POST Consents with schedule.daily.startDate set to D+1 and schedule.daily.quantity as 5, using MANU as the localInstrument with an explicit creditor account and no proxy, sending businessEntity.document.identification and creditor/cpfCnpj containing letters and numbers
		- Expect 201 - Validate response
		- Redirect user to authorize the created consent
		- Call GET Consent
		- Expect 200 - Validate status is AUTHORISED, and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
		- Call POST Payments with 5 payments using appropriate endToEndId for each
		- Expect 201 - Validate response
		- Poll GET Payments for each PaymentID while status is RCVD, PDNG, ACPD or ACCP
		- Expect 200 - Validate response
		- Call GET Payments for all 5 payments
		- Expect all payments are scheduled (SCHD) - Validate response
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
		"resource.debtorAccountType"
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
public class PaymentsApiRecurringPaymentsDailyCoreAlphanumericCnpjTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsDailyCoreAlphanumericCnpjTestModule {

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
}