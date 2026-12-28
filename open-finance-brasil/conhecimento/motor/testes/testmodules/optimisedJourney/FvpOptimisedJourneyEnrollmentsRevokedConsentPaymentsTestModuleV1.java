package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_enrollments_revoked-consent_payments_test-module-v1",
	displayName = "fvp-optimised-journey_enrollments_revoked-consent_payments_test-module-v1",
	summary = """
		Validate that a fully authorised data consent can be manually revoked by the customer and that post-revocation effects are correctly enforced across consents, enrollments, and account data access. After revocation, validate that a payment can still be successfully executed via the enrollment.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") Permissions, sending journey.isLinked = true
		- Expect 201 response — Retrieve consentId.
		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
		- Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint — Expect 200, status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call PAR endpoint including consentId and enrollmentId — Expect 201
		- Redirect the user to authorize the Consent
		- Call GET /enrollments/{enrollmentId} — Expect 200, status is AWAITING_ENROLLMENT, journey present
		- Call the POST fido-registration-options endpoint — Expect 201
		- Call the POST fido-registration endpoint — Expect 204
		- Call the GET enrollments endpoint — Expect 200, status is "AUTHORISED"
		- Call the GET /consents endpoint — Expect 200, status is AUTHORISED, journey present
		- Call the POST Token endpoint with the refresh_token grant
		- Call the GET /resources endpoint using the refresh_token
		- Expects a 200 or 202 - Validate Response
		- If 200 is returned, ensure there is only one resource
		- If 202 is returned:
		- Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
		- Renew the refresh_token
		- Call the POST Token endpoint with the client_credentials grant to renew the consents and payments tokens
		- Call GET /accounts — Ensure there is only one accountId and retrieve it
		- Call DELETE /consents/{consentId} — Expect 204
		- Call GET /consents — Expect 200, status = REJECTED, journey remains populated
		- Call GET /enrollments/{enrollmentId} — Expect 200, status = AUTHORISED, journey present
		- Call GET /balances — Expect 401 or 403
		- Call POST consent with valid payload — Expect 201
		- Call the POST sign-options endpoint — Expect 201
		- Call the POST Token endpoint with the refresh_token grant
		- Call POST consent authorize with FIDO signing, x-bcb-nfc as false — Expect 204
		- Call GET Consent — Expect 200, status is "AUTHORISED"
		- Call the POST pix/payments Endpoint with FIDO_FLOW — Expect 201
		- Poll the GET Payments endpoint until ACSC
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
public class FvpOptimisedJourneyEnrollmentsRevokedConsentPaymentsTestModuleV1 extends AbstractFvpOptimisedJourneyEnrollmentsRevokedConsentPaymentsTestModule {

}
