package net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentWebhook.CreatePaymentConsentWebhookv5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentWebhook.CreatePaymentWebhookV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.AbstractPaymentsWebhookRemoveWebhookWithDcm;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.ValidatePaymentConsentWebhooks;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.ValidatePaymentConsentWebhooksOptionalAmount;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "dcr_api_dcm-pagto-remove-webhook_test-module-v5",
	displayName = "dcr_api_dcm-pagto-remove-webhook_test-module",
	summary = """
		Ensure that the tested institution accepts a DCM request to remove the webhook notification endpoint. This test also ensures that a webhook is retried after a failure message is sent.

		For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Obtain a SSA from the Directory
		- Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`, where the alias is to be obtained from the field alias on the test configuration
		- Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`”]
		- Expect a 201 - Validate Response
		- Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
		- Calls POST Consents Endpoint with localInstrument set as DICT
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments with localInstrument as DICT
		- Expects 201 - Validate response
		- Set the payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} where the alias is to be obtained from the field alias on the test configuration
		- Set the consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`/open-banking/webhook/v1/payments/v5/consents/{consentId} where the alias is to be obtained from the field alias on the test configuration
		- Expect an incoming message, for at most 60 seconds,which must be mtls protected, to be received on the webhook endpoint set for this test
		- Return a 503 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
		- Expect an incoming message, for at most 60 seconds, which must be mtls protected, to be received on the webhook endpoint set for this test
		- Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
		- Call the Get Payments endpoint with the PaymentID
		- Expects status returned to be (ACSC) - Validate Response
		- Call the PUT Registration Endpoint without sending the field "webhook_uris"
		- Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
		- Calls POST Consents Endpoint with localInstrument set as DICT
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments with localInstrument as DICT
		- Expects 201 - Validate response
		- Validate that no webhook is called on the payments webhook endpoints
		- Call the Delete Registration Endpoint
		- Expect a 204 - No Content
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.webhookWaitTime"
	}
)
public class PaymentsWebhookRemoveWebhookWithDcmV5 extends AbstractPaymentsWebhookRemoveWebhookWithDcm {

	private boolean secondAuthCodeFlow = false;
	@Override
	protected void getPaymentAndPaymentConsentEndpoints() {
		call(new ValidateRegisteredEndpoints(
			sequenceOf(
				condition(GetPaymentV5Endpoint.class),
				condition(GetPaymentConsentsV5Endpoint.class))
			)
		);	}

	@Override
	protected void setBrazilPixPaymentObject() {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
	}
	@Override
	protected Class<? extends Condition> setGetPaymentnValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> setPostPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> setPaymentWebhookCreator() {
		return CreatePaymentWebhookV5.class;
	}

	@Override
	protected Class<? extends Condition> setPaymentConsentWebhookCreator() {
		return CreatePaymentConsentWebhookv5.class;
	}

	@Override
	protected void validatePaymentConsentWebhooks() {
		if (!secondAuthCodeFlow) {
			secondAuthCodeFlow = true;
		JsonArray webhooks = env.getObject("webhooks_received_consent").get("webhooks").getAsJsonArray();
		int numberOfWebhooks = 0;
		for (JsonElement webhook : webhooks) {
			String type = OIDFJSON.getString(webhook.getAsJsonObject().get("type"));
			if (type.equals("consent")) {
				numberOfWebhooks++;
			}
		}

		env.putBoolean("payment_consent_webhook_received", false);
		if (numberOfWebhooks > 1) {
			callAndStopOnFailure(ValidatePaymentConsentWebhooksOptionalAmount.class);
		} else {
			callAndStopOnFailure(ValidatePaymentConsentWebhooks.class);
		}
	}
		}

	@Override
	protected void addConsentPurpose() {
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}
}
