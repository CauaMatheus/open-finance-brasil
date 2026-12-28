package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrXConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom.CustomSchedulePaymentsWithDateTooFarInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom.CustomSchedulePaymentsWithRepeatedDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithDateTooFarInTheFutureV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithRepeatedDatesV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule5DailyPaymentsEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule61DailyPaymentsStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.monthly.Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.InsertBrazilPaymentConsentProdValues;

public abstract class AbstractFvpPaymentsApiRecurringPaymentsConsentLimitTestModule extends AbstractFvpDcrXConsentsTestModule {

	protected abstract Class<? extends Condition> paymentConsentErrorValidator();

	@Override
	protected Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest() {
		return SetPaymentsScopeOnTokenEndpointRequest.class;
	}

	@Override
	protected void insertConsentProdValues() {
		callAndStopOnFailure(InsertBrazilPaymentConsentProdValues.class);
	}

	@Override
	protected void runTests() {
		postPaymentExpectingFailure(
			"Daily Scheduling",
			Schedule5DailyPaymentsEndingAfterSchedulingLimit.class,
			EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class
		);

		postPaymentExpectingFailure(
			"Weekly Scheduling",
			Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit.class,
			EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class
		);

		postPaymentExpectingFailure(
			"Monthly Scheduling",
			Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit.class,
			EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class
		);

		// 'schedule.custom.additionalInformation' is a v4-only field; the v5 'custom' object accepts only 'dates'.
		// Use the v5 custom-schedule builders (which omit additionalInformation) so v5 participants don't reject
		// the request with PARAMETRO_INVALIDO before the date-under-test is evaluated.
		Class<? extends AbstractSchedulePayment> invalidDatesSchedule = isPaymentConsentV5()
			? CustomSchedulePaymentsWithDateTooFarInTheFutureV5.class
			: CustomSchedulePaymentsWithDateTooFarInTheFuture.class;
		postPaymentExpectingFailure(
			"Custom Scheduling - Invalid Dates",
			invalidDatesSchedule,
			EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class
		);

		Class<? extends AbstractSchedulePayment> repeatedDatesSchedule = isPaymentConsentV5()
			? CustomSchedulePaymentsWithRepeatedDatesV5.class
			: CustomSchedulePaymentsWithRepeatedDates.class;
		postPaymentExpectingFailure(
			"Custom Scheduling - Repeated Dates",
			repeatedDatesSchedule,
			EnsureErrorResponseCodeFieldWasParametroInvalido.class
		);

		postPaymentExpectingFailure(
			"Daily Scheduling - Limit Exceeded",
			Schedule61DailyPaymentsStarting10DaysInTheFuture.class,
			EnsureErrorResponseCodeFieldWasParametroInvalido.class
		);

		postPaymentExpectingFailure(
			"Weekly Scheduling - Limit Exceeded",
			Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture.class,
			EnsureErrorResponseCodeFieldWasParametroInvalido.class
		);
	}

	@Override
	protected void configureDummyData() {
		super.configureDummyData();
		callAndStopOnFailure(RemovePaymentConsentDate.class);
		if (isPaymentConsentV5()) {
			callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
		}
	}

	protected void postPaymentExpectingFailure(
		String headerText,
		Class<? extends AbstractSchedulePayment> scheduleCondition,
		Class<? extends AbstractEnsureErrorResponseCodeFieldWas> errorCondition) {

		eventLog.startBlock(headerText);
		callAndStopOnFailure(scheduleCondition);
		if (isPaymentConsentV5()) {
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		}
		call(getPaymentsConsentSequence().replace(EnsureConsentResponseCodeWas201.class, condition(EnsureConsentResponseCodeWas422.class)));
		callAndContinueOnFailure(paymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
		env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
		callAndContinueOnFailure(errorCondition, Condition.ConditionResult.FAILURE);
		env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		eventLog.endBlock();
	}
}
