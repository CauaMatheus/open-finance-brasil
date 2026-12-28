package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments.OptimisedJourneyApiSweepingPaymentsInvalidRequestTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_sweeping_invalid-request_test-module-v1",
	displayName = "fvp-optimised-journey_sweeping_invalid-request_test-module-v1",
	summary = """
		Ensure Optimised Journey fails when the journey object is not sent.

		- Call POST /consents with permissions
		- ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true — Expect 201 (retrieve consentId).
		- Call POST /recurring-consents without the journey object
		- Expect 201 — retrieve recurringConsentId (server accepts the request at this stage).
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and recurringConsentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure: Server rejects because the recurring-consent is not linked to the data consent (no linkId), so an authorization code is not created
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpOptimisedJourneyApiSweepingPaymentsInvalidRequestTestModuleV1 extends OptimisedJourneyApiSweepingPaymentsInvalidRequestTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

}
