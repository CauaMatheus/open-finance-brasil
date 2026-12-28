package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsConsentLimitTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule61DailyPaymentsStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.monthly.Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithDateTooFarInTheFutureV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithRepeatedDatesV5;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "payments_api_recurring-payments-consent-limit_test-module_v5",
	displayName = "payments_api_recurring-payments-consent-limit_test-module_v5",
	summary = """
		Ensure that consent for recurring payments cannot be created if it exceeds the consent limit rules

		- Calculate the maximum allowed payment date as D + 2 calendar years
		- Call the POST Consents endpoints with schedule.daily.quantity set as 5 and schedule.daily.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.weekly.dayOfWeek set as SEGUNDA_FEIRA, schedule.weekly.quantity set as 5 and schedule.weekly.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.monthly.dayOfMonth set as 01, schedule.monthly.quantity set as 3 and schedule.monthly.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.custom.dates containing one valid date and another date after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with 2 identical items at schedule.custom.dates field, set as D+1 and D+1
		- Expects 422 - PARAMETRO_INVALIDO
		- Call the POST Consents endpoints with the schedule.daily.startDate field set as D+10 and schedule.daily.quantity as 61
		- Expects 422 - PARAMETRO_INVALIDO
		- Call the POST Consents endpoints with the schedule.weekly.dayOfWeek field set as SEGUNDA_FEIRA, schedule.weekly.startDate field set as D+10 and schedule.weekly.quantity as 61
		- Expects 422 - PARAMETRO_INVALIDO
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
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.paymentAmount"
	}
)
public class PaymentsApiRecurringPaymentsConsentLimitTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsConsentLimitTestModule {

	@Override
	protected AbstractSchedulePayment customScheduleInvalidDate() {
		return new CustomSchedulePaymentsWithDateTooFarInTheFutureV5();
	}

	@Override
	protected AbstractSchedulePayment customScheduleRepeatedDates() {
		return new CustomSchedulePaymentsWithRepeatedDatesV5();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
	}

	@Override
	protected void editConsentRequest() {
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected void performAuthorizationFlow() {
		// Override to add additionalInformation after each schedule change for V5 compliance

		runInBlock("Daily Scheduling", () -> {
			// Schedule already set in onConfigure via parent
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Weekly Scheduling", () -> {
			callAndStopOnFailure(Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit.class);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Monthly Scheduling", () -> {
			callAndStopOnFailure(Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit.class);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Custom Scheduling - Invalid Dates", () -> {
			callAndContinueOnFailure(customScheduleInvalidDate().getClass(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Custom Scheduling - Repeated Dates", () -> {
			callAndStopOnFailure(customScheduleRepeatedDates().getClass());
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Daily Scheduling - Limit Exceeded", () -> {
			callAndStopOnFailure(Schedule61DailyPaymentsStarting10DaysInTheFuture.class);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Weekly Scheduling - Limit Exceeded", () -> {
			callAndStopOnFailure(Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture.class);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		fireTestFinished();
	}
}
