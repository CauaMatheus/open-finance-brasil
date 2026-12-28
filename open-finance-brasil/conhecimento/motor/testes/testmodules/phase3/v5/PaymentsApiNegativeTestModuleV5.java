package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiNegativeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_negative_test-module_v5",
	displayName = "Payments Consents API test module for dict local instrument",
	summary = """
		Ensure an error status in sent on different inconsistent scenarios (Reference Error 2.2.2.5/2.2.2.6)

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		1. 1. Ensure error when currency is different between consents and payment
		- Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
		- Expects 201 - Validate Error
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments Endpoint with a different currency
		- Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		- Validate error message
		- If no errors are found:
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		2. 2. Ensure error when the amount is different between consent and payment
		- Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
		- Expects 201
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments Endpoint with different amount
		- Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		- Validate error message
		- If no errors are found:
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		3. 3. Ensure POST payments can only be called with authorization code flow
		- Calls POST Consents Endpoint with valid payload
		- Expects 201 - Validate Response
		- Calls the POST Payments Endpoint with client_credentials token
		- Expects 401
		- Validate error message
		4. 4. Ensure POST payment is successful when valid payload is sent
		- Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
		- Expects 201
		- Redirects the user to authorize the consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments Endpoint with valid payload
		- Expects 201 - Validate Response
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (ACSC) - Validate Response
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
public class PaymentsApiNegativeTestModuleV5 extends AbstractPaymentsApiNegativeTestModule {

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

}
