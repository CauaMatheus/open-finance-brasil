package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiPixPaymentsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.AddContractDebtorProdValuesToConfig;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_automatic-pix_test-module-v1",
	displayName = "fvp-optimised-journey_automatic-pix_test-module-v1",
	summary = """
		Ensure an optimised journey cannot be executed with automatic pix payments API.

		- Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with automatic pix fields sending journey.isLinked as True
		- Expect 201
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and recurringConsentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure and an authorization code is not created
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status is REJECTED with rejectedBy as 'DETENTORA' and reason is set to "FLUXO_NAO_SUPORTADO_PRODUTO".
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".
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
		"resource.creditorName",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorCpfCnpj"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.consentUrl",
	"resource.resourceUrl",
	"resource.contractDebtorName",
	"resource.contractDebtorIdentification",
})
public class FvpOptimisedJourneyApiPixPaymentsTestModuleV1 extends OptimisedJourneyApiPixPaymentsTestModuleV1 {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(AddContractDebtorProdValuesToConfig.class);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

}
