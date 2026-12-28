package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_1-3_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling-successful-retry_1-3_test-module_v2-2-1",
	summary = """
		Ensure a recurring-payment is scheduled and store information necessary to run a retry test.

		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as TRUE, and not sending firstPayment information
		- Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
		- Schedule automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 for this Auth Server ID, for D+2 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used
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
@ScheduleTestModule(targetTestModule = AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry2Of3TestModuleV2n2.class, scheduleGroup = EnumScheduleGroup.AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_SUCCESSFUL_RETRY)
public class AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry1Of3TestModuleV2n2 extends AutomaticPaymentsApiAutomaticPixSchedulingRetry1Of3TestModuleV2n2 {
}
