package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequestWithIsLinked;
import net.openid.conformance.openbanking_brasil.specLoader.consents.CopyBuiltRequestBodyToConsentEndpointRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.LoadConsentsV3n4SpecInEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractClientCredentialsGrantFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersOptimisedJourney;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetContentTypeApplicationJson;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.SeedSemanticDocumentsForConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_optimised-journey-not-offered_test-module_v3-4-0",
	displayName = "Ensure an institution that does not offer the Optimised Journey refuses a consent carrying isLinked",
	summary = """
		Ensure that an institution that does not offer the Optimised Journey refuses any consent carrying isLinked = true, whatever the permission set.

		- This module runs when 'Consents - Offers Optimised Journey' is set to False on the test configuration. It is skipped when the field is set to True
		- Call POST /consents with a permission set that is valid for a consent but not for the Optimised Journey ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ"), sending isLinked = true
		- Expect 422 - reason = COMBINACAO_PERMISSOES_INCORRETA
		- Call POST /consents with the complete set of the accounts permission group, which is the valid set for the Optimised Journey ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), sending isLinked = true
		- Expect 422 - reason = COMBINACAO_PERMISSOES_INCORRETA
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf",
		"resource.offersOptimisedJourney"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class ConsentsApiOptimisedJourneyNotOfferedTestModuleV3n4 extends AbstractClientCredentialsGrantFunctionalTestModule {

	private static final OPFPermissionsEnum[] OPTIMISED_JOURNEY_PERMISSIONS = {
		OPFPermissionsEnum.ACCOUNTS_READ,
		OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
		OPFPermissionsEnum.RESOURCES_READ,
		OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ
	};

	private static final OPFPermissionsEnum[] PERMISSIONS_INVALID_FOR_OPTIMISED_JOURNEY = {
		OPFPermissionsEnum.ACCOUNTS_READ,
		OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
		OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ,
		OPFPermissionsEnum.RESOURCES_READ,
		OPFPermissionsEnum.EXCHANGES_READ
	};

	@Override
	protected void preConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		callAndStopOnFailure(CheckOffersOptimisedJourney.class);
		if ("true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY))) {
			fireTestSkipped("'" + CheckOffersOptimisedJourney.FIELD_LABEL + "' is set to True in the test "
				+ "configuration; this module only applies when the institution does not offer the Optimised Journey.");
		}
	}

	@Override
	protected void runTests() {
		toggleSkipPagination(true);
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(GetConsentV3Endpoint.class));
		callAndStopOnFailure(SeedSemanticDocumentsForConsentRequest.class);
		callAndStopOnFailure(LoadConsentsV3n4SpecInEnvironment.class);

		postLinkedConsentExpectingRefusal("a permission set the Optimised Journey does not accept",
			PERMISSIONS_INVALID_FOR_OPTIMISED_JOURNEY);
		postLinkedConsentExpectingRefusal("the accounts permission set of the Optimised Journey",
			OPTIMISED_JOURNEY_PERMISSIONS);
	}

	private void postLinkedConsentExpectingRefusal(String description, OPFPermissionsEnum... permissions) {
		runInBlock("POST /consents with isLinked and " + description, () -> {
			callAndStopOnFailure(SetContentTypeApplicationJson.class);
			new ScopesAndPermissionsBuilder(env, eventLog)
				.addScopes(OPFScopesEnum.CONSENTS)
				.addPermissions(permissions)
				.build();
			call(sequenceOf(
				condition(PrepareToPostConsentRequest.class),
				condition(BuildPostConsentsRequestWithIsLinked.class),
				condition(CopyBuiltRequestBodyToConsentEndpointRequest.class),
				condition(FAPIBrazilAddExpirationToConsentRequest.class),
				condition(CreateRandomFAPIInteractionId.class),
				condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
				condition(CallConsentEndpointWithBearerTokenAnyHttpMethod.class)
			));
		});
		runInBlock("Validate the POST /consents response for " + description + " - expect 422 COMBINACAO_PERMISSOES_INCORRETA", () -> {
			env.mapKey(EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
			call(sequenceOf(
				condition(EnsureConsentResponseCodeWas422.class)
					.dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE),
				condition(PostConsentOASValidatorV3n4.class)
					.dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE),
				condition(EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta.class)
					.dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE)
			));
			env.unmapKey(EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta.RESPONSE_ENV_KEY);
		});
	}
}
