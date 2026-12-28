package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyEnrollmentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentRevokedByUser;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreatePatchEnrollmentsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentCancelledFromWas.EnsureEnrollmentCancelledFromWasIniciadora;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentRevocationReasonWas.EnsureEnrollmentRevocationReasonWasRevogadoManualmente;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareRejectionOrRevocationReasonForPatchRequest.PrepareRevocationReasonRevogadoManualmenteForPatchRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPatchEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureJourneyObjectIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_enrollments_revoked-enrollment_test-module-v1",
	displayName = "optimised-journey_enrollments_revoked-enrollment_test-module-v1",
	summary = """
		Validate that a fully authorised payments enrollment can be manually revoked by the user/TPP and that post-revocation effects are correctly reflected on both the enrollment and the linked data consent.

		- Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ”) Permissions, sending journey.isLinked = true
		- Expect 201 response — Retrieve consentId.
		- GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
		- Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call PAR endpoint including consentId and enrollmentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect a Successful authorization with an authorization code created
		- Call GET /enrollments/{enrollmentId}.
		- Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
		- Call the POST fido-registration-options endpoint
		- Expect a 201 response — Extract the challenge
		- Create the FIDO Credentials and create the attestationObject
		- Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response — Check if the status is "AUTHORISED"
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
		- Call PATCH /enrollments/{enrollmentId}
		- Expect 204
		- Call GET /enrollments/{enrollmentId}
		- Expect 200 — ensure status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" and journey is present.
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"directory.discoveryUrl",
		"directory.client_id",
		"directory.apibase",
	}
)

public class OptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1 extends AbstractOptimisedJourneyEnrollmentsCoreTestModule {

	@Override
	protected void executeTestSteps() {
		super.executeTestSteps();
		callPatchEnrollmentsEndpoint();
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasRevoked(), "REVOKED");
		callAndContinueOnFailure(EnsureEnrollmentRevocationReasonWasRevogadoManualmente.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureEnrollmentCancelledFromWasIniciadora.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureJourneyObjectIsPresent.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(LoadConsentsAccessToken.class, Condition.ConditionResult.FAILURE);
		fetchConsentToCheckStatus("REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureConsentRevokedByUser.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureJourneyObjectIsPresent.class, Condition.ConditionResult.FAILURE);
	}

	protected void callPatchEnrollmentsEndpoint() {
		useClientCredentialsAccessToken();
		runInBlock("Call PATCH enrollments - Expects 204", () -> {
			callAndStopOnFailure(PrepareRevocationReasonRevogadoManualmenteForPatchRequest.class);
			PostEnrollmentsResourceSteps patchEnrollmentsSteps = new PostEnrollmentsResourceSteps(
				new PrepareToPatchEnrollments(),
				CreatePatchEnrollmentsRequestBodyToRequestEntityClaims.class,
				true);
			call(patchEnrollmentsSteps);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}
}
