package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereAreOneAcscAndOneRjctPayments;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1",
	summary = """
		This test ensures the new payment retry has been executed successfully. This test module should be executed between 09h00pm and 11h59pm.

		- Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
		- Expect a 200 response - Validate the response, ensure there are two payments, one of them with status RJCT, the other containing originalRecurringPaymentId equal to the first RJCT RecurringPaymentId, and its status is ACSC, and the payment date is set to before today or today.
		- Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
public class AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry3Of3TestModuleV2n2 extends AutomaticPaymentsApiAutomaticPixSchedulingRetry3Of3TestModuleV2n2 {

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereAreOneAcscAndOneRjctPayments();
	}
}
