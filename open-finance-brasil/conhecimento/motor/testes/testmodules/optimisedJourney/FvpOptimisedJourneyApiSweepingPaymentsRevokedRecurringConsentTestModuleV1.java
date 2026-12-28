package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments.OptimisedJourneyApiSweepingPaymentsRevokedRecurringConsentTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-optimised-journey_sweeping_revoked-recurring-consent_test-module-v1",
	displayName = "fvp-optimised-journey_sweeping_revoked-recurring-consent_test-module-v1",
	summary = """
		Validate that revoking the payments consent updates both resources correctly while the journey remains populated.

		- Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked
		- Expect 201
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and recurringConsentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect a Successful authorization with an authorization code created
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status is AUTHORISED
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
		- Call GET /recurring-consents/{recurringConsentId}.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
		- Call PATCH /recurring-consents/{recurringConsentId}
		- Expect 200
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 — ensure status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey is present.
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey is present.
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",

		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName"
	}
)
public class FvpOptimisedJourneyApiSweepingPaymentsRevokedRecurringConsentTestModuleV1 extends OptimisedJourneyApiSweepingPaymentsRevokedRecurringConsentTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}
}
