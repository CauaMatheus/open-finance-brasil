package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideScopeWithOpenIdConsents;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiInvalidPermissionsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddProductTypeToPhase2Config;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertProdCpfValueToConfigIfAbsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.BrazilFvpDcrConfigureClientSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_invalid-permissions_test-module-v1",
	displayName = "fvp-optimised-journey_invalid-permissions_test-module-v1",
	summary = """
		Ensure Failure when an optimised journey consent is created with incorrect permissions.

		- This test will be skipped if the authorisation server does not have a consents endpoint available.
		- Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") sending isLinked = true
		- Expect 422 — reason = COMBINACAO_PERMISSOES_INCORRETA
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
public class FvpOptimisedJourneyApiInvalidPermissionsTestModuleV1 extends OptimisedJourneyApiInvalidPermissionsTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(InsertProdCpfValueToConfigIfAbsent.class);
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		// The consents endpoint is the product under test. Resolve it softly so a participant without
		// it skips before DCR instead of interrupting; the negative test only applies where it exists.
		return sequenceOf(condition(GetConsentV3Endpoint.class)
			.onFail(Condition.ConditionResult.WARNING).dontStopOnFailure());
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(OverrideScopeWithOpenIdConsents.class);
		callAndStopOnFailure(AddProductTypeToPhase2Config.class);
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(getConsentAndResourceV2EndpointSequence()));
		String consentUrl = env.getString("config", "resource.consentUrl");
		if (Strings.isNullOrEmpty(consentUrl) || !consentUrl.matches("^https://.*?/open-banking/consents/v\\d+/consents$")) {
			fireTestSkipped("Authorisation Server does not have consent url available");
		}
		call(new BrazilFvpDcrConfigureClientSequence(
			getVariant(ClientAuthType.class),
			jarm.isTrue(),
			getVariant(FAPI1FinalOPProfile.class)));
	}

	@Override
	public void cleanup() {
		eventLog.startBlock("Unregister dynamically registered client");
		call(condition(UnregisterDynamicallyRegisteredClient.class)
			.skipIfObjectsMissing("client")
			.onSkip(Condition.ConditionResult.INFO)
			.onFail(Condition.ConditionResult.FAILURE)
			.dontStopOnFailure());
		eventLog.endBlock();
	}
}
