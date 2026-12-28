package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixRetryEndpointTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringConsentIdToQuery;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureNoFirstPaymentInformationIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ExtractRecurringPaymentIdToPaymentIdArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ExtractRefreshTokenFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.LogRetryAuxTestResults;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.AbstractEditRecurringPaymentsBodyToSetDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.AbstractEnsureRecurringPaymentsRejectionReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTest.AbstractSetConfigurationFieldsForRetryTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractAutomaticPaymentsApiAutomaticPixVerificationTestModule extends AbstractAutomaticPaymentsAutomaticPixRetryEndpointTestModule {

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}

	@Override
	protected void performAuthorizationFlow() {
		extractFromConfig();
		createClientCredentialsToken();
		getAndValidateRecurringConsent();
		callAndStopOnFailure(getEnsureIsRetryAcceptedCondition().getClass());
		callAndStopOnFailure(EnsureNoFirstPaymentInformationIsPresent.class);
		getAndValidateRecurringPaymentsList();
		callAndStopOnFailure(ExtractRecurringPaymentIdToPaymentIdArray.class);
		callAndStopOnFailure(ExtractRefreshTokenFromConfig.class);
		callAndStopOnFailure(LogRetryAuxTestResults.class);
		onPostAuthorizationFlowComplete();
	}

	protected void extractFromConfig() {
		String recurringConsentId = getFieldFromConfig(env, "consent_id");
		String recurringPaymentId = getFieldFromConfig(env, "payment_id");
		env.putString("consent_id", recurringConsentId);
		env.putString("payment_id", recurringPaymentId);
	}

	private String getFieldFromConfig(Environment env, String field) {
		return env.getString("config", field);
	}

	@Override
	protected void getAndValidateRecurringPaymentsList() {
		runInBlock("Call GET recurring-payments endpoint to check all payments", () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
			callAndStopOnFailure(SetResourceMethodToGet.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndStopOnFailure(AddRecurringConsentIdToQuery.class);
			callAndStopOnFailure(CallProtectedResource.class);
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndContinueOnFailure(EnsureMatchingFAPIInteractionId.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
			validateResponse();
		});
	}

	@Override
	protected void validateResponse() {
		callAndContinueOnFailure(getPaymentsByConsentIdValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(getEnsureThereArePaymentsCondition().getClass(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(getEnsurePaymentListDatesCondition().getClass(), Condition.ConditionResult.FAILURE);
		validateFinalState();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasAcsc.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected AbstractSetConfigurationFieldsForRetryTest getSetConfigurationFieldsForRetryTestCondition() {
		return null;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected void configurePayment() {
		// not needed
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return null;
	}

	@Override
	protected AbstractEditRecurringPaymentsBodyToSetDate setPaymentDateCondition() {
		return null;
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
	protected Class<? extends Condition> postPaymentValidator() {
		return null;
	}
}
