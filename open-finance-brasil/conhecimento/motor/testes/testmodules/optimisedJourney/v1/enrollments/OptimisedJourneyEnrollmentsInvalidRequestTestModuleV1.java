package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyEnrollmentsUnhappyPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.FAPIBrazilAddEnrollmentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddPaymentsToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_enrollments-invalid-request_test-module-v1",
	displayName = "optimised-journey_enrollments-invalid-request_test-module-v1",
	summary = """
		Ensure Optimised Journey fails when journey object is not sent.

		- Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ”) Permissions, sending journey.isLinked = true
		- Expect 201 response — Retrieve consentId.
		- GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and not sending journey
		- Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call PAR endpoint including consentId and enrollmentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure and an authorization code is not created
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy=ASPSP, reason="INTERNAL_SECURITY_REASON".
		- Call GET /enrollments/{enrollmentId}.
		- Expect 200 — Ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom="DETENTORA".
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

public class OptimisedJourneyEnrollmentsInvalidRequestTestModuleV1 extends AbstractOptimisedJourneyEnrollmentsUnhappyPath {

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class,
				condition(EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR.class))
			.insertAfter(FAPIBrazilAddEnrollmentIdToClientScope.class, condition(AddPaymentsToClientScope.class));
	}
}
