package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiQRESMismatchedConsentPaymentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_qres-mismatched-consent-payment_test-module_v5",
	displayName = "Payments Consents API test module for QRES local instrument with mismatched QR codes",
	summary = """
		Ensure payment fails when the payment QR code differs from the consented one (Reference Error 2.2.2.6)

		- Call POST Consent with valid QRES
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments Endpoint with a different city on the qrcode
		- Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		- Validate Error message
		- If no errors are found:
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl"
	}
)
public class PaymentsApiQRESMismatchedConsentPaymentTestModuleV5 extends AbstractPaymentsApiQRESMismatchedConsentPaymentTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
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

	@Override
	protected Class<? extends Condition> paymentInitiationErrorValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}


	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
