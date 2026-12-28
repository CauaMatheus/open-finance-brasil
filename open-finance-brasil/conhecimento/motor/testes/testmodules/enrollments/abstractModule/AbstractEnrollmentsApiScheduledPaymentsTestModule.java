package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.testmodule.TestModule;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureDailyLimitSetTo1BRL;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionLimitSetTo1BRL;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasConsumed;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrPdngV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractPaymentIdFromLastPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractTwoLastPaymentIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchNextPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.StorePaymentIdsInEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;


public abstract class AbstractEnrollmentsApiScheduledPaymentsTestModule extends AbstractEnrollmentsApiPaymentsCoreTestModule {

	protected abstract AbstractSchedulePayment schedulingCondition();

	protected abstract void schedulingSteps();

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndStopOnFailure(EnsureDailyLimitSetTo1BRL.class);
		callAndStopOnFailure(EnsureTransactionLimitSetTo1BRL.class);
	}

	@Override
	protected void configPaymentsFlow() {
		callAndStopOnFailure(RemovePaymentConsentDate.class);
		callAndStopOnFailure(schedulingCondition().getClass());
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
		super.configPaymentsFlow();
	}

	@Override
	protected void updatePaymentConsent() {
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpOrPdngV2.class;
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasSchd.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void validatePaymentsResponse() {
		call(postPaymentValidationSequence());

		callAndStopOnFailure(ExtractPaymentIdFromLastPayment.class);
		extractNPaymentIds();
		callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);

		runRepeatSequence();
		validateFinalState();
		runInBlock("Validate that all the remaining payments are SCHD", this::validateAllPayments);
		fetchConsentToCheckStatus("CONSUMED", new EnsurePaymentConsentStatusWasConsumed());
	}

	protected void extractNPaymentIds() {
		callAndStopOnFailure(ExtractTwoLastPaymentIds.class);
		callAndStopOnFailure(StorePaymentIdsInEnvironment.class);
	}

	protected void runRepeatSequence() {
		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.validationSequence(this::getPaymentValidationSequence)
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

	@Override
	protected void executeFurtherSteps() {
	}

	@Override
	protected void performFinalCleanup() {
		schedulingSteps();
		super.performFinalCleanup();
	}

	@Override
	protected void configureDictInfo() {}

	@Override
	public void cleanup() {
		if (TestModule.Result.FAILED.equals(getResult())) {
			super.cleanup();
		}
	}
}
