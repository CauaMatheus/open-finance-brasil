package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsConsentsJsonAcceptHeaderJwtReturnedTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_json-accept-header-jwt-returned_test-module_v5",
	displayName = "Payments Consents API test module which sends an accept header of JSON and expects a JWT",
	summary = """
		Ensure a JWT is returned when a JSON accept header is sent

		- Calls POST Consents Endpoint
		- Expects 201 - Validate Response
		- Calls GET Consents Endpoint with a JSON accept header
		- Expects 200 or 406
		- If a 200 is returned, ensure it is a JWT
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
public class PaymentsConsentsJsonAcceptHeaderJwtReturnedTestModuleV5 extends AbstractPaymentsConsentsJsonAcceptHeaderJwtReturnedTestModule {

	@Override
	protected void postConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		super.postConfigure(config, baseUrl, externalUrlOverride);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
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
