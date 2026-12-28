package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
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
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3",
	displayName = "fvp-enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3",
	summary = """
		Ensure a recurring consent for sweeping accounts cannot be successfully authorized.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call the POST recurring-consents endpoint with sweeping accounts data
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 422 - PARAMETRO_INVALIDO
		- Call GET recurring consent
		- Expect 200 - Validate if status is "RJCT" and rejectionReason FLUXO_NAO_SUPORTADO_PRODUTO
		- Call the PATCH Enrollments {EnrollmentID}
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
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorName",
		"resource.creditorCpfCnpj",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorName",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpEnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3 extends EnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	public void cleanup() {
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
				userAuthorisationCodeAccessToken();
			}
		});
	}
}
