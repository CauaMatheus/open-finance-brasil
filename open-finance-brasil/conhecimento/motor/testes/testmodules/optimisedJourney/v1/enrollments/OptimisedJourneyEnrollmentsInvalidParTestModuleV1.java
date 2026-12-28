package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyEnrollmentsUnhappyPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.FAPIBrazilAddEnrollmentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.SetClientScopeToOnlyConsentId;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_enrollments-invalid_par_test-module-v1",
	displayName = "optimised-journey_enrollments-invalid_par_test-module-v1",
	summary = """
		Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked enrollmentId.

		- Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
		- Expect 201 — retrieve consentId
		- Call POST /enrollments sending journey.isLinked as True
		- Expect 201 — retrieve enrollmentId; status = AWAITING_RISK_SIGNALS
		- Call POST /enrollments/{enrollmentId}/risk-signals with appropriate payload
		- Expect 204
		- Call GET /enrollments/{enrollmentId}
		- Expect 200 — status = AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call PAR endpoint including only consentId (omit enrollmentId)
		- Expect 201 — retrieve request_uri
		- Redirect the user using request_uri
		- Expect failure and an authorization code is not created
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
		- Call GET /enrollments/{enrollmentId}
		- Expect 200 — ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"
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

public class OptimisedJourneyEnrollmentsInvalidParTestModuleV1 extends AbstractOptimisedJourneyEnrollmentsUnhappyPath {

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.skip(FAPIBrazilAddEnrollmentIdToClientScope.class, "Not required for this test")
			.then(condition(SetClientScopeToOnlyConsentId.class));
	}
}
