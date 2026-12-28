package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.CalculateAmountOfPaymentsToExceedDailyLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractDailyLimitFromEnrollmentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractTransactionLimitFromEnrollmentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasConsumed;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountToTransactionLimitOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractFiveLastPaymentIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractPaymentIdFromLastPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchNextPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrPdngOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule5DailyPaymentsStarting1DayInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractEnrollmentsApiExcessiveDailyLimitSchdTestModule extends AbstractEnrollmentsApiPaymentsCoreTestModule {

	protected int amountOfPayments;
	protected int currentPayment = 0;

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		if (currentPayment < amountOfPayments) {
			return super.getPaymentPollStatusCondition();
		}
		return CheckPaymentPollStatusRcvdOrPdngOrAccpOrAcpdV2.class;
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndStopOnFailure(ExtractTransactionLimitFromEnrollmentResponse.class);
		callAndStopOnFailure(ExtractDailyLimitFromEnrollmentResponse.class);
	}

	@Override
	protected void configPaymentsFlow() {
		setAmountOfPayments();
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(SetPaymentAmountToTransactionLimitOnConsent.class);
		if (currentPayment == amountOfPayments - 1) {
			callAndStopOnFailure(RemovePaymentConsentDate.class);
			callAndStopOnFailure(Schedule5DailyPaymentsStarting1DayInTheFuture.class);
			if (isPaymentsApiV5()) {
				callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
				callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
			}
		}
		super.configPaymentsFlow();
	}

	@Override
	protected void updatePaymentConsent() {
		if (currentPayment < amountOfPayments) {
			super.updatePaymentConsent();
		}
	}

	@Override
	protected void configureDictInfo() {}

	@Override
	protected void validatePaymentsResponse() {
		if (currentPayment < amountOfPayments) {
			super.validatePaymentsResponse();
		} else {
			callAndStopOnFailure(ExtractPaymentIdFromLastPayment.class);
			callAndStopOnFailure(ExtractFiveLastPaymentIds.class);
			callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);
			super.validatePaymentsResponse();
			runInBlock("Validate that all the remaining payments are SCHD", this::validateAllPayments);
			fetchConsentToCheckStatus("CONSUMED", new EnsurePaymentConsentStatusWasConsumed());
		}
	}

	@Override
	protected void validateFinalState() {
		if (currentPayment < amountOfPayments) {
			super.validateFinalState();
		} else {
			callAndStopOnFailure(EnsurePaymentStatusWasSchd.class);
		}
	}

	protected void pollEveryPaymentById() {
		String lastPaymentId = env.getString("payment_id");
		for (JsonElement element : env.getObject("payment_ids").getAsJsonArray("paymentIds")) {
			String paymentId = OIDFJSON.getString(element);
			runInBlock(String.format("Poll the GET Payments endpoint for payment %s", paymentId), () -> {
				env.putString("payment_id", paymentId);
				pollPaymentById();
			});
		}
		env.putString("payment_id", lastPaymentId);
	}

	protected void pollPaymentById() {
		repeatSequence(this::getPaymentByIdPollSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	protected ConditionSequence getPaymentByIdPollSequence() {
		return getPaymentsValidationRepeatSequence()
			.replace(PrepareToFetchNextPayment.class, condition(PrepareToFetchPayment.class))
			.replace(EnsurePaymentStatusWasSchd.class, condition(getPaymentPollStatusCondition()));
	}

	protected void validateAllPayments() {
		pollEveryPaymentById();
		repeatSequence(this::getPaymentsValidationRepeatSequence)
			.untilTrue("no_more_payments")
			.trailingPause(5)
			.times(50)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	protected ConditionSequence getPaymentsValidationRepeatSequence() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(PrepareToFetchNextPayment.class),
			condition(SetResourceMethodToGet.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeader.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(EnsureMatchingFAPIInteractionId.class),
			condition(EnsurePaymentStatusWasSchd.class),
			condition(getPaymentValidator())
		);
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		configPaymentsFlow();
		if (currentPayment < amountOfPayments) {
			isEnrollmentsFlowComplete = true;
			currentPayment++;
			eventLog.log(getName(), String.format("Starting execution of payment flow #%d", currentPayment));
			performPreAuthorizationSteps();
			makeRefreshTokenCall();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			fireTestFinished();
		}
	}

	protected void setAmountOfPayments() {
		callAndStopOnFailure(CalculateAmountOfPaymentsToExceedDailyLimit.class);
		amountOfPayments = env.getInteger("amount_of_payments");
	}

	@Override
	protected void executeFurtherSteps() {}

	protected abstract Class<? extends Condition> getPaymentConsentValidator();
}
