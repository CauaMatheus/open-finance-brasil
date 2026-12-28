package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.async.AbstractPaymentsApiScheduledPixAsynchronousVerification22TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.CallEnrollmentsEndpointWithBearerToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GetEnrollmentStatus;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreatePatchEnrollmentsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.enums.EnrollmentStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareRejectionOrRevocationReasonForPatchRequest.PrepareRevocationReasonRevogadoManualmenteForPatchRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToFetchEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPatchEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5",
	displayName = "enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5",
	summary = """
		Ensure scheduled payments are successfully executed.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.
		- Call the PATCH Enrollments {EnrollmentID}
		- Expects 204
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
		"consent_id",
		"payment_id",
		"refresh_token",
		"enrollment_id"
	}
)
public class EnrollmentsApiScheduledPixVerification22TestModuleV2n3 extends AbstractPaymentsApiScheduledPixAsynchronousVerification22TestModule {

	@Override
	public void testCleanup() {
		cleanupEnrollment();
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
