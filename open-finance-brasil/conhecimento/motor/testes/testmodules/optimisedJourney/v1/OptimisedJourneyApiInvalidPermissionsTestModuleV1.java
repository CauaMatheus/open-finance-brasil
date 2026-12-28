package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.client.CallConsentEndpointWithBearerToken;
import net.openid.conformance.condition.client.EnsureHttpStatusCodeIs201;
import net.openid.conformance.condition.client.ExtractConsentIdFromConsentEndpointResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilConsentEndpointResponseValidatePermissions;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.NextCallExpectedToFail;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyIsLinkedToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta;
import net.openid.conformance.openbanking_brasil.testmodules.support.resource.EnsureHttpStatusIs422;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_invalid-permissions_test-module-v1",
	displayName = "optimised-journey_invalid-permissions_test-module-v1",
	summary = """
		Ensure Failure when optimised journey consent is created with incorrect permissions.

		- Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") sending journey.isLinked = true
		- Expect 422 — reason = COMBINACAO_PERMISSOES_INCORRETA
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName"
	}
)

public class OptimisedJourneyApiInvalidPermissionsTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule {

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		// This module only submits POST /consents and asserts the 422 rejection; it never
		// calls the accounts API, so only the consents endpoint is required during configuration.
		return sequenceOf(condition(GetConsentV3Endpoint.class));
	}

	@Override
	protected void setupResourceEndpoint() {
		// This module only submits POST /consents and asserts the 422 rejection; it never calls the
		// accounts resource and discovers only the consents endpoint, so resource.resourceUrl is empty.
		// The inherited setupResourceEndpoint() would throw "Missing Resource URL" via
		// SetProtectedResourceUrlToSingleResourceEndpoint, but the consent POST still needs the 'resource'
		// env object, so run only GetResourceEndpointConfiguration (which creates it from config.resource).
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		scopesAndPermissionsBuilder.addPermissions(
				OPFPermissionsEnum.ACCOUNTS_READ,
				OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
				OPFPermissionsEnum.RESOURCES_READ,
				OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ,
				OPFPermissionsEnum.EXCHANGES_READ)
			.addScopes(
				OPFScopesEnum.ACCOUNTS,
				OPFScopesEnum.RESOURCES,
				OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void performAuthorizationFlow() {
		call(createOBBPreauthSteps().insertAfter(FAPIBrazilAddExpirationToConsentRequest.class,
			condition(AddJourneyIsLinkedToConsentRequest.class))
			.insertBefore(CallConsentEndpointWithBearerToken.class, condition(NextCallExpectedToFail.class))
			.replace(EnsureHttpStatusCodeIs201.class,condition(EnsureHttpStatusIs422.class))
			.skip(FAPIBrazilConsentEndpointResponseValidatePermissions.class, "Not needed in this test")
			.skip(ExtractConsentIdFromConsentEndpointResponse.class, "Not needed in this test")
			.skip(FAPIBrazilAddConsentIdToClientScope.class, "Not needed in this test"));
		env.mapKey(EnsureErrorResponseCodeFieldWasParametroNaoInformado.RESPONSE_ENV_KEY,"consent_endpoint_response_full");
		callAndStopOnFailure(EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta.class);
		env.unmapKey(EnsureErrorResponseCodeFieldWasParametroNaoInformado.RESPONSE_ENV_KEY);
		fireTestFinished();
	}
}
