package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyEnrollmentsCoreTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_enrollments-core_test-module-v1",
	displayName = "optimised-journey_enrollments-core_test-module-v1",
	summary = """
		Ensure an optimised journey can be executed successfully for no redirect journey API.

		- Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set isLinked to true.
		- Expect 201 response — Retrieve consentId.
		- GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True and linkId containing data-consent Id (URN)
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

public class OptimisedJourneyEnrollmentsCoreTestModuleV1 extends AbstractOptimisedJourneyEnrollmentsCoreTestModule {

}
