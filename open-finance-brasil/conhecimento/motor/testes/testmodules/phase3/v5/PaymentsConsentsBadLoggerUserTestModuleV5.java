package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrPaymentsConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp_payments_consents_api_bad-logged_test-module_v5",
	displayName = "FAPI1-Advanced-Final: Brazil DCR happy flow without authentication flow",
	summary = """
		This test will try to use the recently created DCR to access a Payments Consent V5 Call with a dummy, but well-formatted payload to make sure that the server will read the request but won’t be able to process it.

		- Create a client by performing a DCR against the provided server - Expect Success
		- Validate that the provided URI follows the expected pattern for payments-consents V5
		- Generate a token with the client_id created using client_credentials grant with payments scope
		- Use the token to call the POST Payments Consents API with a pre-defined payload
		- If the Institution returns a 529 instead of a 201, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529.
		- Expect the server to accept the message and return a 201 - Validate the response_body and make sure the JWT has been correctly signed by the key registered on the A.S.
		""",
	profile = "FAPI1-Advanced-Final",
	configurationFields = {
		"server.authorisationServerId",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"directory.client_id",
		"directory.apibase",
		"resource.consentUrl",
		"resource.brazilOrganizationId"
	}
)
public class PaymentsConsentsBadLoggerUserTestModuleV5 extends AbstractFvpDcrPaymentsConsentsTestModule {
	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}