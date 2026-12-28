package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsPurposeValidationUnhappyPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_consent-purpose-validation-unhappy-path-invalid-combination_test-module_v5",
	displayName = "Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule",
	summary = """
		Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule

		- Call POST Consent with data/payment/purpose as IMMEDIATE and data/payment/schedule/single as D+2
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/date as D
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/date as D
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as WITHDRAW and data/payment/schedule/single as D+2
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as CHANGE and data/payment/schedule/single as D+2
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/schedule/daily as D+1
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/schedule/single as D+1
		- Expects 422 - PROPOSITO_INVALIDO - validate error message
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
public class PaymentsPurposeValidationUnhappyPathTestModuleV5 extends AbstractPaymentsPurposeValidationUnhappyPathTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
