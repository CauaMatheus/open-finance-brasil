package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.async;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractFvpPaymentApiSchedulingAsynchronousTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule2DailyPaymentsStarting1DayInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrPdngV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.Schedule3Days5AMBRL;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_scheduled-pix-verification_1-2_test-module_v5",
	displayName = "payments_api_scheduled-pix-verification_1-2_test-module_v5",
	summary = """
		Ensure two payments are scheduled and store information necessary for the verification test.

		- Call the POST Consents endpoint with the schedule.daily field set quantity as 2, startDate as D+1 and amount as 1.00 BRL.
		- Expects 201 - Validate response
		- Redirect the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if the status is "AUTHORISED" and validate response
		- Call the POST Payments Endpoint for the 2 Payments with date as D+1 and D+2, using the appropriate endToEndId and amount as 1.00 BRL.
		- Expects 201 - Validate Response
		- Poll the GET Payments {PaymentID} endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
		- Expect 200 - Validate Response and ensure status is SCHD in both of them
		- Schedule payments_api_scheduled-pix-verification_2-2_test-module_v5 for this Auth Server ID, for D+3 at 5AM BRT, saving the consentID, paymentIDs and refreshToken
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
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj",
		"resource.creditorProxy"
	}
)
@ScheduleTestModule(targetTestModule = PaymentsApiScheduledPixAsynchronousVerification22TestModuleV5.class, scheduleGroup = EnumScheduleGroup.PAYMENTS_API_SCHEDULED_PIX_VERIFICATION)
public class PaymentsApiScheduledPixVerification12TestModuleV5 extends AbstractFvpPaymentApiSchedulingAsynchronousTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new Schedule2DailyPaymentsStarting1DayInTheFuture();
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpOrPdngV2.class;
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

	// payment_id2 is the last payment created, already polled and checked by the base flow
	@Override
	protected void validateAllPayments() {
		runInBlock("Call the GET Payments endpoint for the first payment, expecting SCHD", () -> {
			env.putString("payment_id", env.getString("payment_id1"));
			runRepeatSequence();
			validateFinalState();
		});
	}

	@Override
	protected void performFinalCleanup() {
		schedulingSteps();
		super.performFinalCleanup();
	}

	protected void schedulingSteps() {
		callAndContinueOnFailure(Schedule3Days5AMBRL.class, Condition.ConditionResult.FAILURE);
	}
}
