package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments.OptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_enrollments_revoked-enrollment_test-module-v1",
	displayName = "fvp-optimised-journey_enrollments_revoked-enrollment_test-module-v1",
	summary = """
		Validate that a fully authorised payments enrollment can be manually revoked by the user/TPP and that post-revocation effects are correctly reflected on both the enrollment and the linked data consent.

		- Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ") Permissions, sending journey.isLinked = true
		- Expect 201 response — Retrieve consentId.
		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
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
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",

		"directory.discoveryUrl",
		"directory.client_id",
		"directory.apibase",
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"directory.discoveryUrl",
	"directory.client_id",
	"directory.apibase",
})
public class FvpOptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1 extends OptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}
}
