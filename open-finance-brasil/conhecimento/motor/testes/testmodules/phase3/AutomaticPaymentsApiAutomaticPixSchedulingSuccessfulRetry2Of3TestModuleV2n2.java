package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1",
	summary = """
		Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

		- Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
		- Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
		- Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
		- Expect a 200 response - Validate the response and extract its fields.
		- Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
		- Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
		- Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
		- Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
		- Schedule the automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used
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
		"resource.creditorCpfCnpj",
		"resource.schedulingRetryAcceptedRecurringConsentId",
		"resource.schedulingRetryAcceptedRecurringPaymentId",
		"resource.schedulingRetryAcceptedClientId",
		"resource.schedulingRetryAcceptedRefreshToken"
	}
)
@ScheduleTestModule(targetTestModule = AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry3Of3TestModuleV2n2.class, scheduleGroup = EnumScheduleGroup.AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_SUCCESSFUL_RETRY)
public class AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry2Of3TestModuleV2n2 extends AutomaticPaymentsApiAutomaticPixSchedulingRetry2Of3TestModuleV2n2 {

	@Override
	protected void configurePayment() {
		super.configurePayment();
		runInBlock("Ensure the creditor account and the debtor account are at different institutions", () ->
			callAndStopOnFailure(EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent.class));
	}
}
