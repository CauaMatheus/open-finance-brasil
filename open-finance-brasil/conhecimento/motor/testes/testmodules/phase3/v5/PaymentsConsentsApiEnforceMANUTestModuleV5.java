package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;


import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsConsentsApiEnforceMANUTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_manu-fail_test-module_v5",
	displayName = "Payments Consents API test module for manu local instrument",
	summary = """
		Ensure error if a proxy or qrcode is sent when localInstrument is MANU (Ref Error 2.2.2.8)

		- Calls POST Consents Endpoint with localInstrument as MANU and QRCode with email on the payload
		- Expects 422 DETALHE_PAGAMENTO_INVALIDO - validate error message
		- Calls POST Consents Endpoint with localInstrument as MANU and proxy with email on the payload
		- Expects 422 DETALHE_PAGAMENTO_INVALIDO - validate error message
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
public  class PaymentsConsentsApiEnforceMANUTestModuleV5 extends AbstractPaymentsConsentsApiEnforceMANUTestModule {

	@Override
	protected void postConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		super.postConfigure(config, baseUrl, externalUrlOverride);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

}
