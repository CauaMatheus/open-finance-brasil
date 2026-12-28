package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.payments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjPaymentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfigDictCnpjKey;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectDICTCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectDICTCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourcePaymentAmountToCentralBankDefinedDictAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "payments_api_dict-pix-response_alphanumeric_cnpj_test-module_v5",
	displayName = "payments_api_dict-pix-response_alphanumeric_cnpj_test-module_v5",
	summary = """
		Ensure responses are valid when localInstrument is DICT. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). This test module validates whether the payment will reach the ACSC status. Set the payload as business entity if the 'Payment Consent - CNPJ' field is present. The creditor side of the consent (the alphanumeric CNPJ Pix key and its account) is fixed and resolves against the alphanumeric CNPJ entry registered in the Sandbox DICT. The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119. The payment amount is fixed at 11.11, the value the Central Bank defined for this test case.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call POST Consents with localInstrument as DICT, sending businessEntity and creditor/cpfCnpj containing letters and numbers
		- Expect 201 - Validate response
		- Redirect the user to authorize the created consent
		- Call GET Consent
		- Expect 200 - Validate status is AUTHORISED and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
		- Call POST Payments with localInstrument as DICT
		- Expect 201 - Validate response
		- Poll GET Payments with the created PaymentID while status is RCVD, ACCP or ACPD
		- Expect definitive state (ACSC) - Validate response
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
public class PaymentsApiDictPixResponseAlphanumericCnpjTestModuleV5 extends AbstractAlphanumericCnpjPaymentsTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(SelectDICTCodeLocalInstrument.class);
		callAndStopOnFailure(SelectDICTCodePixLocalInstrument.class);
	}

	@Override
	protected Class<? extends Condition> fixedPaymentAmountCondition() {
		return SetResourcePaymentAmountToCentralBankDefinedDictAmount.class;
	}

	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddPaymentConsentRequestBodyToConfigDictCnpjKey.class;
	}

	// After GET consent (AUTHORISED), verify businessEntity (if a PJ CNPJ was configured) and creditor cpfCnpj are alphanumeric.
	@Override
	protected void validateGetConsentResponse() {
		super.validateGetConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		if (env.getString("config", "resource.businessEntityIdentification") != null) {
			callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
		}
		callAndContinueOnFailure(validateCnpjAtPath("$.data.creditor.cpfCnpj"), Condition.ConditionResult.FAILURE);
		env.unmapKey("resource_endpoint_response_full");
	}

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
