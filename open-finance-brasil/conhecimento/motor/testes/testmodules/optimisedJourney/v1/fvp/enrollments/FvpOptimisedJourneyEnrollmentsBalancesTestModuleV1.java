package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_enrollments-balances_test-module-v1",
	displayName = "fvp-optimised-journey_enrollments-balances_test-module-v1",
	summary = """
		Ensure an optimised journey can be executed successfully via the no-redirect journey API, with a full payment cycle and balance validation.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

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
		- Call the POST fido-registration endpoint
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response — Check if the status is "AUTHORISED"
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
		- Call the POST Token endpoint with the refresh_token grant
		- Call the GET /resources endpoint using the refresh_token
		- Expect a 200 or 202 - Validate Response
		- If 200 is returned, ensure there is only one resource
		- If 202 is returned:
		- Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
		- Renew the refresh_token
		- Call GET /accounts — Ensure there is only one accountId and retrieve it.
		- Call GET /accounts/{accountId}/balances — Retrieve original availableAmount.amount
		- Call POST consent with valid payload
		- Expect 201 — Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 — Validate response and extract challenge
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, sending x-bcb-nfc as false
		- Expect 204
		- Call GET Consent — Expect 200, status is "AUTHORISED"
		- Call the POST pix/payments Endpoint with authorisationFlow as FIDO_FLOW
		- Expect 201 — Validate Response
		- Poll the GET Payments endpoint until ACSC
		- POLL the GET /accounts/{accountId}/balances for up to 10 minutes until availableAmount has decreased by 1.00 BRL
		- Call GET /accounts/{accountId}/overdraft-limits — Expect 200
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /enrollments
		- Call PATCH /enrollments/{enrollmentId} — Expect 204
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
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj",
		"directory.discoveryUrl",
		"directory.client_id",
		"directory.apibase"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"directory.discoveryUrl",
	"directory.client_id",
	"directory.apibase"
})
public class FvpOptimisedJourneyEnrollmentsBalancesTestModuleV1 extends AbstractFvpOptimisedJourneyEnrollmentsBalancesTestModule {

}
