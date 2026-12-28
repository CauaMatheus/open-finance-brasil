package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixRetryPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.AbstractEditRecurringPaymentsBodyToSetDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToOneDayInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.AbstractEnsureIsRetryAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.EnsureIsRetryAcceptedTrue;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.AbstractEnsurePaymentListDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.EnsureOnePaymentForToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereIsOneRjctPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.AbstractEnsureRecurringPaymentsRejectionReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTest.AbstractSetConfigurationFieldsForRetryTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.CheckCurrentTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.Schedule1Day9PMBRL;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractAutomaticPaymentsApiAutomaticPixSchedulingRetry2TestModule extends AbstractAutomaticPaymentsAutomaticPixRetryPathTestModule {

	protected abstract Class<? extends Condition> patchPaymentValidator();

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
		extractFromConfig();
	}

	@Override
	protected AbstractSetConfigurationFieldsForRetryTest getSetConfigurationFieldsForRetryTestCondition() {
		return null;
	}

	@Override
	protected void configurePaymentDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToOneDayInTheFuture.class);
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence()
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class));
	}

	@Override
	protected void performAuthorizationFlow(){
		createClientCredentialsToken();
		getAndValidateRecurringConsent();
		getAndValidateRecurringPaymentsList();
		getAndValidateOriginalRecurringPayment();
		createRefreshToken();
		postAndValidateRecurringPaymentRetry();
		callAndStopOnFailure(CheckCurrentTime.class);
		onPostAuthorizationFlowComplete();
	}

	protected void postAndValidateRecurringPaymentRetry() {
		useClientCredentialsAccessToken();
		configurePayment();
		requestProtectedResource();
	}

	@Override
	protected void validateResponse() {
		storeRetryInformation();
		call(postPaymentValidationSequence());
		runRepeatSequence();
		validateFinalState();
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasSchd.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected AbstractEnsureIsRetryAccepted getEnsureIsRetryAcceptedCondition() {
		return new EnsureIsRetryAcceptedTrue();
	}

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereIsOneRjctPayment();
	}

	@Override
	protected void ensureThereArePayments() {
		callAndStopOnFailure(getEnsureThereArePaymentsCondition().getClass());
	}

	@Override
	protected AbstractEnsurePaymentListDates getEnsurePaymentListDatesCondition() {
		return new EnsureOnePaymentForToday();
	}

	@Override
	protected AbstractEnsureRecurringPaymentsRejectionReason rejectionReasonCondition() {
		return null;
	}

	@Override
	protected AbstractEnsureErrorResponseCodeFieldWas errorCodeCondition() {
		return null;
	}

	@Override
	protected AbstractEditRecurringPaymentsBodyToSetDate setPaymentDateCondition() {
		return new EditRecurringPaymentsBodyToSetDateToOneDayInTheFuture();
	}

	@Override
	protected boolean skipDemandNewE2EIdCheck() {
		return true;
	}

	protected void extractFromConfig() {
		String recurringConsentId = getFieldFromConfig(env, "consent_id");
		String recurringPaymentId = getFieldFromConfig(env, "payment_id");
		String refreshToken = getFieldFromConfig(env, "refresh_token");
		env.putString("consent_id", recurringConsentId);
		env.putString("payment_id", recurringPaymentId);
		env.putString("refresh_token", refreshToken);
	}

	private String getFieldFromConfig(Environment env, String field) {
		return env.getString("config", field);
	}

	@Override
	protected void performFinalCleanup() {
		super.performFinalCleanup();
		if (getResult() != Result.FAILED) {
			schedulingSteps();
		}
	}

	protected void schedulingSteps() {
		callAndContinueOnFailure(Schedule1Day9PMBRL.class, Condition.ConditionResult.FAILURE);
	}
}
