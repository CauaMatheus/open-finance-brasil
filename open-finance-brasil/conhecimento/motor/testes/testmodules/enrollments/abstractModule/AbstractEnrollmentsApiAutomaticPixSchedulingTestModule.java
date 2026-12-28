package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.testmodule.TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddAutoLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToSetExpirationTo180DaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.AddRecurringConsentIdToPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetUserDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.webhook.ExtractRecurringPaymentId;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureEnrollmentResponseContainsRecurringPaymentsInitiatePermission;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.SetPaymentAuthorisationFlowToFidoFlow;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractEnrollmentsApiAutomaticPixSchedulingTestModule extends AbstractEnrollmentsApiAutomaticPaymentsCoreTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	protected void createPostEnrollments() {
		call(createPostEnrollmentsSteps().replace(SetPaymentsScopeOnTokenEndpointRequest.class,
			condition(SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class)));
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(EnsureEnrollmentResponseContainsRecurringPaymentsInitiatePermission.class,
			Condition.ConditionResult.FAILURE);
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment();
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected void configAutomaticPaymentsFlow() {
		callAndStopOnFailure(AddAutoLocalInstrument.class);
		super.configAutomaticPaymentsFlow();
	}

	@Override
	protected void postAndValidateAutomaticPaymentsConsent() {
		super.postAndValidateAutomaticPaymentsConsent();
		callAndStopOnFailure(AddRecurringConsentIdToPaymentBody.class);
	}

	@Override
	protected void configurePaymentDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture.class);
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToSetExpirationTo180DaysInTheFuture.class);
		callAndStopOnFailure(SetPaymentReferenceForSemanalPaymentV2n2.class);
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
	}

	@Override
	protected void configureCreditorFields() {
		callAndStopOnFailure(EditRecurringPaymentBodyToSetUserDefinedCreditorAccount.class);
		callAndStopOnFailure(EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj.class);
	}

	@Override
	protected void postAndValidateRecurringPayment() {
		runInBlock("Ensure the creditor account and the debtor account are at different institutions", () ->
			callAndStopOnFailure(EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent.class));
		super.postAndValidateRecurringPayment();
	}

	@Override
	protected ConditionSequence getRecurringPaymentsSequence() {
		return super.getRecurringPaymentsSequence()
			.insertAfter(SetResourceMethodToPost.class, condition(SetPaymentAuthorisationFlowToFidoFlow.class));
	}

	@Override
	protected Class<? extends Condition> getRecurringPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpV2.class;
	}

	@Override
	protected void validateFinalRecurringPaymentState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasSchd.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void executeFurtherSteps() {
		storeRetryInformation();
	}

	protected void storeRetryInformation() {
		callAndStopOnFailure(ExtractRecurringPaymentId.class);
		String recurringConsentId = env.getString("consent_id");
		String recurringPaymentId = env.getString("payment_id");
		String refreshToken = env.getString("token_endpoint_response", "refresh_token");

		env.putString("paymentId", recurringPaymentId);
		env.putString("consent_id", recurringConsentId);
		if (refreshToken != null) {
			env.putString("refresh_token", refreshToken);
		}
	}

	@Override
	protected void performFinalCleanup() {
		super.performFinalCleanup();
		if (getResult() != TestModule.Result.FAILED) {
			schedulingSteps();
		}
	}

	protected abstract void schedulingSteps();

	@Override
	public void cleanup() {
		if (TestModule.Result.FAILED.equals(getResult())) {
			runIndependentCleanupSteps(this::cleanupRecurringConsentOnFailure, this::cleanupEnrollment);
		}
	}

	private void cleanupRecurringConsentOnFailure() {
		if (env.getString("consent_id") != null) {
			runInBlock("Patch recurring consent (on 1-2 failure) - Revoking if applicable", () -> {
				env.putBoolean("expects_self_link", false);
				useClientCredentialsAccessToken();
				String consentUrl = env.getString("config", "resource.consentUrl");
				String consentId = env.getString("consent_id");
				env.putString("consent_url", String.format("%s/%s", consentUrl, consentId));
				env.putString("http_method", "PATCH");
				call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
					.skip(PrepareToPatchConsentRequest.class, "URL already set for recurring consent")
					.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
						condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
			});
		}
	}
}
