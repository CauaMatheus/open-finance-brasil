package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.Schedule3Days;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1",
	summary = """
		Ensure a recurring-payment is scheduled and store information necessary for the verification test.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
		- Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
		- Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
		- Schedule automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used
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
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification"
	}
)
@ScheduleTestModule(targetTestModule = AutomaticPaymentsApiAutomaticPixVerification22TestModuleV2n2.class, scheduleGroup = EnumScheduleGroup.AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING)
public class AutomaticPaymentsApiAutomaticPixScheduling12TestModuleV2n2 extends AbstractAutomaticPaymentsApiAutomaticPixSchedulingTestModule {

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment();
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected void requestProtectedResource() {
		if (!validationStarted) {
			runInBlock("Ensure the creditor account and the debtor account are at different institutions", () ->
				callAndStopOnFailure(EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent.class));
		}
		super.requestProtectedResource();
	}

	@Override
	protected void schedulingSteps() {
		callAndContinueOnFailure(Schedule3Days.class, Condition.ConditionResult.FAILURE);
	}
}
