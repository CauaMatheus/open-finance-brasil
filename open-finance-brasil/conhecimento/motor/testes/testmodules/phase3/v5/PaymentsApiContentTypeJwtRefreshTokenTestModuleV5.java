package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiContentTypeJwtRefreshTokenTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_contenttype-jwt-refreshtoken_test-module_v5",
	displayName = "Payments API v5 test module for refresh token rotation and accept header",
	summary = """
		This test is a PIX Payments current date test that aims to test both the refresh token rotation expected behavior and also how the institution must handles the accept header when it's not sent as application/jwt

		- Call POST token endpoint using client-credentials grant, however request the scopes="payments" and "openid"
		- Expect 200 - Make sure token has been issued with only payments scope, ignoring the openid additional scope, and returning the scope optional object in line with https://www.rfc-editor.org/rfc/rfc6749#section-3.3
		- Create consent with valid e-mail payload, localInstrument to be set to DICT
		- Call the POST Consents endpoints, set header "accept": "\\*/\\*"
		- Expects 201 - Make sure a JWT is returned - Validate response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED" and validate response
		- Call the POST token endpoint with refresh token grant
		- Expect a new access token to be generated - Make sure the refresh token hasn’t been rotated
		- Call the POST Payments Endpoint with the token obtained from the refresh token grant, set header "accept": "\\*/\\*"
		- Expects 201 - Make sure a JWT is returned - Validate response
		- Call the GET Payments endpoint with token issued with client_credentials grant, set header "accept": "\\*/\\*"
		- Expects either a 200 - make sure response is JWT
		- Call the GET Payments endpoint with token issued with client_credentials grant, set header "accept": "application/json"
		- Expects either a 200 or a 406 response - If 200 make sure response is JWT
		- Call the GET Consents endpoint with token issued with client_credentials grant, set header "accept": "\\*/\\*"
		- Expects either a 200 - make sure response is JWT - Make sure that the self link returned is exactly equal to the requested URI
		- Call the GET Consents endpoint with token issued with client_credentials grant, set header "accept": "application/json"
		- Expects either a 200 or a 406 response - If 200 make sure response is JWT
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
		"resource.paymentAmount"
	}
)
public class PaymentsApiContentTypeJwtRefreshTokenTestModuleV5 extends AbstractPaymentsApiContentTypeJwtRefreshTokenTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected  Class<? extends Condition> postPaymentConsentValidator(){
		return PostPaymentsConsentOASValidatorV5.class;
	}
	@Override
	protected  Class<? extends Condition> postPaymentValidator(){
		return PostPaymentsPixOASValidatorV5.class;
	}
	@Override
	protected  Class<? extends Condition> getPaymentConsentValidator(){
		return GetPaymentsConsentOASValidatorV5.class;
	}
	@Override
	protected  Class<? extends Condition> getPaymentValidator(){
		return GetPaymentsPixOASValidatorV5.class;
	}
	@Override
	protected  Class<? extends Condition> paymentConsentErrorValidator(){
		return PostPaymentsConsentOASValidatorV5.class;
	}


}
