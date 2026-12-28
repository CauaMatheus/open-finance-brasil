package net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5;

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
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.AbstractPaymentsWebhookWithDcmWrongWebhookTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "dcr_api_dcm-pagto-wrong-webhook_test-module-v5",
	displayName = "dcr_api_dcm-pagto-wrong-webhook_test-module",
	summary = """
		Ensure that the tested institution validates the field webhook_uris matches the software_api_webhook_uris on the SSA and correctly returns an error if this is not working as expected.

		For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`

		- Obtain a SSA from the Directory
		- Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`, where the alias is to be obtained from the field alias on the test configuration
		- Call the Registration Endpoint, but send the field "webhook_uris" equal to:[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`/open-banking/webhook/v1”]
		- Expect a 400 error - Validate institution returns error field as “invalid_webhook_uris”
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
		"resource.webhookWaitTime"
	}
)
public class PaymentsWebhookWithDcmWrongWebhookTestModuleV5 extends AbstractPaymentsWebhookWithDcmWrongWebhookTestModule {
	@Override
	protected void getPaymentAndPaymentConsentEndpoints() {
		call(new ValidateRegisteredEndpoints(
			sequenceOf(
				condition(GetPaymentV5Endpoint.class),
				condition(GetPaymentConsentsV5Endpoint.class))
			)
		);
	}

	@Override
	protected Class<? extends Condition> setGetPaymentnValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}
	@Override
	protected void setBrazilPixPaymentObject() {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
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
}
