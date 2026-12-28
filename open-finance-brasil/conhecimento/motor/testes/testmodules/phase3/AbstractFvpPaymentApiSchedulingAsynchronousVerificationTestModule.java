package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsurePaymentDateIsBeforeToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.CreatePaymentIdsArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractFvpPaymentApiSchedulingAsynchronousVerificationTestModule extends AbstractFvpPaymentApiSchedulingAsynchronousTestModule {

	@Override
	protected ConditionSequence getPaymentsValidationRepeatSequence() {
		return super.getPaymentsValidationRepeatSequence()
			.insertAfter(EnsurePaymentStatusWasSchd.class, condition(EnsurePaymentDateIsBeforeToday.class))
			.replace(EnsurePaymentStatusWasSchd.class, condition(EnsurePaymentStatusWasAcsc.class))
			.then(condition(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class));
	}

	@Override
	protected void requestProtectedResource() {
		validationStarted = true;
		eventLog.startBlock(currentClientString() + "Validating payments status");
		validateResponse();
		eventLog.endBlock();
	}

	@Override
	protected void validateResponse() {
		runInBlock("Validate that all the payments are ACSC and before today", this::validateAllPayments);
	}

	protected void extractFromConfig() {
		String consentId = getFieldFromConfig(env, "consent_id");
		String paymentId1 = getFieldFromConfig(env, "payment_id1");
		String paymentId2 = getFieldFromConfig(env, "payment_id2");
		env.putString("consent_id", consentId);
		env.putString("payment_id1", paymentId1);
		env.putString("payment_id2", paymentId2);
		callAndStopOnFailure(CreatePaymentIdsArray.class);
	}

	private String getFieldFromConfig(Environment env, String field) {
		return env.getString("config", field);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		extractFromConfig();
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return null;
	}

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return null;
	}

	@Override
	protected void extractNPaymentIds() {}

	@Override
	protected void performAuthorizationFlow() {
		extractFromConfig();
		createClientCredentialsToken();
		performPostAuthorizationFlow();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		useClientCredentialsAccessToken();
		requestProtectedResource();
		onPostAuthorizationFlowComplete();
	}

	protected void createClientCredentialsToken() {
		runInBlock("Create a client_credentials token", () -> {
			call(callTokenEndpointShortVersion());
		});
	}

	@Override
	public void testCleanup() {
		patchConsentsToCancel();
	}

	@Override
	protected void pollRemainingPayments() {
	}

	@Override
	protected void validateAllPayments() {
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		super.validateAllPayments();
	}
}
