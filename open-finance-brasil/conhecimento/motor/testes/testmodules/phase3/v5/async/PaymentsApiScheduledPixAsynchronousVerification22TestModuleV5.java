package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.async;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_scheduled-pix-verification_2-2_test-module_v5",
	displayName = "payments_api_scheduled-pix-verification_2-2_test-module_v5",
	summary = """
		Ensure scheduled payments are successfully executed.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"consent_id",
		"payment_id",
		"refresh_token"
	}
)
public class PaymentsApiScheduledPixAsynchronousVerification22TestModuleV5 extends AbstractPaymentsApiScheduledPixAsynchronousVerification22TestModule {
}
