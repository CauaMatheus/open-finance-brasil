package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.OptionallyAllow201Or422;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom.CustomSchedulePaymentsWithDateTooFarInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom.CustomSchedulePaymentsWithRepeatedDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule5DailyPaymentsEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule61DailyPaymentsStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.monthly.Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilPreAuthorizationErrorAgnosticSteps;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiRecurringPaymentsConsentLimitTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		//Not needed for this test
		return null;	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		//Not needed for this test
		return null;	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		//Not needed for this test
		return null;	}

	@Override
	protected void configureDictInfo() {
		//Not needed for this test
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(RemovePaymentConsentDate.class);
		callAndStopOnFailure(Schedule5DailyPaymentsEndingAfterSchedulingLimit.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilPreAuthorizationErrorAgnosticSteps(addTokenEndpointClientAuthentication)
			.insertAfter(OptionallyAllow201Or422.class,
				condition(paymentConsentErrorValidator())
					.dontStopOnFailure()
					.onFail(Condition.ConditionResult.FAILURE)
					.skipIfStringMissing("validate_errors")
			)
			.skip(FAPIBrazilAddConsentIdToClientScope.class, "Will not call token endpoint")
			.insertAfter(AddFAPIAuthDateToResourceEndpointRequest.class,condition(AddFAPIInteractionIdToResourceEndpointRequest.class))
			.insertBefore(AddFAPIAuthDateToResourceEndpointRequest.class,condition(CreateRandomFAPIInteractionId.class));
	}

	@Override
	protected void performAuthorizationFlow() {

		runInBlock("Daily Scheduling", () -> {
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Weekly Scheduling", () -> {
			callAndStopOnFailure(Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit.class);
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Monthly Scheduling", () -> {
			callAndStopOnFailure(Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit.class);
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Custom Scheduling - Invalid Dates", () -> {
			callAndContinueOnFailure(customScheduleInvalidDate().getClass(), Condition.ConditionResult.FAILURE);
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Custom Scheduling - Repeated Dates", () -> {
			callAndStopOnFailure(customScheduleRepeatedDates().getClass());
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Daily Scheduling - Limit Exceeded", () -> {
			callAndStopOnFailure(Schedule61DailyPaymentsStarting10DaysInTheFuture.class);
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		runInBlock("Weekly Scheduling - Limit Exceeded", () -> {
			callAndStopOnFailure(Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture.class);
			editConsentRequest();
			call(createOBBPreauthSteps());
			callAndContinueOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			paymentConsentErrorValidator();
			env.mapKey(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
		});

		fireTestFinished();
	}

	protected void editConsentRequest() {}

	protected AbstractSchedulePayment customScheduleInvalidDate() {
		return new CustomSchedulePaymentsWithDateTooFarInTheFuture();
	}

	protected AbstractSchedulePayment customScheduleRepeatedDates() {
		return new CustomSchedulePaymentsWithRepeatedDates();
	}

	protected abstract Class<? extends Condition> paymentConsentErrorValidator();

}
