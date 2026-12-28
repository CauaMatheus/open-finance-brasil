package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.FAPIBrazilGetKeystoreJwksUri;
import net.openid.conformance.condition.client.FAPIBrazilSignPaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AbstractAutomaticPaymentsApiAutomaticPixVerificationTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreateDummyPaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureNoFirstPaymentInformationIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.AbstractEnsureIsRetryAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.EnsureIsRetryAcceptedFalse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.AbstractEnsurePaymentListDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.EnsureOnePaymentForBeforeToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereIsOneAcscPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.CallEnrollmentsEndpointWithBearerToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GetEnrollmentStatus;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreatePatchEnrollmentsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.enums.EnrollmentStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareRejectionOrRevocationReasonForPatchRequest.PrepareRevocationReasonRevogadoManualmenteForPatchRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToFetchEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPatchEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3",
	displayName = "enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3",
	summary = """
		Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

		- Call the GET recurring-consents endpoint with the stored Consent ID and a client_credentials token.
		- Expect a 200 response - Ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
		- Expect a 200 response - Ensure there is one payment, the status is ACSC, and the payment date is set to before today
		- Call the PATCH recurring-consents endpoint with the consent ID - Revoking
		- Call the PATCH enrollments endpoint with the enrollment ID
		- Expect 204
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
		"resource.enrollmentsUrl",
		"resource.brazilOrganizationId",
		"directory.keystore",
		"enrollment_id"
	}
)
public class EnrollmentsApiAutomaticPixScheduling22TestModuleV2n3 extends AbstractAutomaticPaymentsApiAutomaticPixVerificationTestModule {

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereIsOneAcscPayment();
	}

	@Override
	protected AbstractEnsurePaymentListDates getEnsurePaymentListDatesCondition() {
		return new EnsureOnePaymentForBeforeToday();
	}

	@Override
	protected AbstractEnsureIsRetryAccepted getEnsureIsRetryAcceptedCondition() {
		return new EnsureIsRetryAcceptedFalse();
	}

	@Override
	protected Class<? extends Condition> getPaymentsByConsentIdValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return null;
	}

	@Override
	protected void getAndValidateRecurringConsent() {
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		callAndStopOnFailure(CreateDummyPaymentConsentRequest.class);
		callAndStopOnFailure(FAPIBrazilSignPaymentConsentRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		runInBlock("Validate recurring-consent", () -> {
			callAndContinueOnFailure(EnsureConsentResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(getEnsureIsRetryAcceptedCondition().getClass(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureNoFirstPaymentInformationIsPresent.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void validateResponse() {
		callAndContinueOnFailure(getEnsureThereArePaymentsCondition().getClass(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(getEnsurePaymentListDatesCondition().getClass(), Condition.ConditionResult.FAILURE);
		validateFinalState();
	}

	@Override
	public void cleanup() {
		runIndependentCleanupSteps(this::cleanupRecurringConsent, this::cleanupEnrollment);
	}

	private void cleanupRecurringConsent() {
		if (env.getString("consent_id") != null) {
			runInBlock("Patch recurring consent - Revoking if applicable", () -> {
				useClientCredentialsAccessToken();
				String consentUrl = env.getString("config", "resource.consentUrl");
				String consentId = env.getString("consent_id");
				env.putString("consent_url", String.format("%s/%s", consentUrl, consentId));
				env.putString("http_method", "PATCH");
				callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
				callAndStopOnFailure(FAPIBrazilGetKeystoreJwksUri.class);
				call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
					.skip(PrepareToPatchConsentRequest.class, "URL already set for recurring consent")
					.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
						condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
			});
		}
	}

	private void cleanupEnrollment() {
		call(new ValidateRegisteredEndpoints(GetEnrollmentsV2Endpoint.class));
		String enrollmentId = env.getString("config", "enrollment_id");
		String enrollmentsUrl = env.getString("config", "resource.enrollmentsUrl");
		if (enrollmentId != null && enrollmentsUrl != null) {
			env.putString("enrollment_id", enrollmentId);
			runInBlock("Patch enrollments - Expects 204 - Skipping if enrollment not AUTHORISED", () -> {
				callAndStopOnFailure(ExpectJWTResponse.class);
				callAndStopOnFailure(PrepareToFetchEnrollmentsRequest.class);
				callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
				callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
				callAndContinueOnFailure(CallEnrollmentsEndpointWithBearerToken.class, Condition.ConditionResult.INFO);
				callAndContinueOnFailure(GetEnrollmentStatus.class, Condition.ConditionResult.INFO);
				if (env.getString("enrollment_status") != null && env.getString("enrollment_status").equals(EnrollmentStatusEnum.AUTHORISED.toString())) {
					useClientCredentialsAccessToken();
					callAndStopOnFailure(PrepareRevocationReasonRevogadoManualmenteForPatchRequest.class);
					PostEnrollmentsResourceSteps patchEnrollmentsSteps = new PostEnrollmentsResourceSteps(
						new PrepareToPatchEnrollments(),
						CreatePatchEnrollmentsRequestBodyToRequestEntityClaims.class,
						true
					);
					call(patchEnrollmentsSteps);
					callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
				}
			});
		}
	}
}
