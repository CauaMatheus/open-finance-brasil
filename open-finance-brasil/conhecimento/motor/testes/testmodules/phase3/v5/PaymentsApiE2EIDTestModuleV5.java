package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;


import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiE2EIDTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_e2eid_test-module_v5",
	displayName = "Payments API E2EID test module",
	summary = """
		Validate that the server is correctly validating if a correct E2EID field is being sent before accepting the PIX Payments requests

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the POST Consent API with DICT initiation type using a valid e-mail proxy key
		- Expects 201 - Validate Response
		- Redirect the user to authorize the Consent
		- Call GET Consent, with the same idempotency id used at POST Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments without sending an E2EID
		- Expects 400 in JSON or a 422 JWT. For a 422 returned code must be set to "PARAMETRO_NAO_INFORMADO"
		- Call the POST Consents API
		- Redirect the user to authorize the Consent
		- Calls the POST Payments API with a bad E2EID which sets the month field to 13
		- Expects a 400 in JSON or a 422 JWT. For a 422 returned code must be set to "PARAMETRO_INVALIDO"
		- Call the POST Consents API
		- Redirect the user to authorize the Consent
		- Calls the POST Payments API with a valid E2EID
		- Expects a success 201
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (ACSC) with matching E2EID - Validate Response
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
public class PaymentsApiE2EIDTestModuleV5 extends AbstractPaymentsApiE2EIDTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected void createPaymentErrorValidator() {
		callAndContinueOnFailure(PostPaymentsPixOASValidatorV5.class, Condition.ConditionResult.FAILURE);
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
