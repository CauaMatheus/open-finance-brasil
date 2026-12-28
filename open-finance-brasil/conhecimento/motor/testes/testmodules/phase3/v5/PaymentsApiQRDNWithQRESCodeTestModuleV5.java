package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiQRDNWithQRESCodeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddQrdnPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.InjectQRCodeWithRealEmailIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SelectQRDNCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_qrdn-with-qres-code_test-module_v5",
	displayName = "Payments Consents API test module for QRDN local instrument with a QRES code",
	summary = """
		Ensure that payment fails when the localInstrument is QRDN but the qrcode is a QRES (Reference Error 2.2.2.8)

		- Call POST Consent with localInstrument as QRDN but the “qrcode” field with a valid static QRcode
		- Expects 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error message
		- **If no errors are identified:**
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Ensure an error is returned and that the authorization code was not sent back
		- Call GET Consent
		- Expects 200 - Validate if Status is REJECTED and rejectionReason is QRCODE_INVALIDO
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
		"resource.paymentAmount",
		"resource.brazilQrdnPaymentConsent"
	}
)
public class PaymentsApiQRDNWithQRESCodeTestModuleV5 extends AbstractPaymentsApiQRDNWithQRESCodeTestModule {

	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddQrdnPaymentConsentRequestBodyToConfig.class;
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(SelectQRDNCodePixLocalInstrument.class);
		callAndStopOnFailure(InjectQRCodeWithRealEmailIntoConfig.class);
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
