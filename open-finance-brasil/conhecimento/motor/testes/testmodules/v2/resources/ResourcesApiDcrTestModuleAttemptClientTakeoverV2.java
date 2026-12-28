package net.openid.conformance.openbanking_brasil.testmodules.v2.resources;

import net.openid.conformance.openbanking_brasil.testmodules.AbstractDcrTestModuleAttemptClientTakeover;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddProductTypeToPhase2Config;
import net.openid.conformance.openbanking_brasil.testmodules.support.BuildResourcesConfigResourceUrlFromConsentUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithDadosClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithDadosClientThatHasClientSpecificJwks;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideScopeWithAllDadosScopes;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetDirectoryInfo;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "dcr_api_dados-attempt-client-takeover_test-module_v2",
	displayName = "Resources API V2 DCR test: attempt to take over client",
	summary = """
		Obtains a software statement from the Brazil directory (using a client hardcoded into the test suite), registers a new client on the target authorization server then, using valid keys/SSA/etc from a different valid client, attempts to take over the original client. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		- Using a hardcoded client with only the DADOS role, retrieves from the directory its SSA
		- Performs a DCR on the provided authorization server -> Expects a success
		- Performs a PUT on the registration endpoint with the same configuration -> Expects a success
		- Changes the certificates used to the second set of certificates that do not belong to the DADOS client created but to a client with a DADOS role from a different organization
		- Attempts 'GET' on client configuration endpoint using MTLS certificate for the second client -> Expects Success
		- Using the second client with only the DADOS role, retrieves from the directory its SSA
		- Performs a DCR on the provided authorization server with the second client -> Expects a success
		- Performs a PUT on the registration endpoint using the SSA from the second client with the certificate from the first client -> Expects a failure
		- Performs a PUT on the registration endpoint using the SSA from the second client with the certificate from the second client -> Expects a success
		- DELETEs the second registered client from the authorization server
		- DELETEs the first registered client from the authorization server
		""",
	profile = "FAPI1-Advanced-Final",
	configurationFields = {
		"server.discoveryUrl",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.client_id"
	}
)
// hide various config values from the FAPI base module we don't need
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPaymentConsent",
	"resource.brazilPixPayment"

})
public class ResourcesApiDcrTestModuleAttemptClientTakeoverV2 extends AbstractDcrTestModuleAttemptClientTakeover {

	@Override
	protected void configureClient() {

		callAndStopOnFailure(AddProductTypeToPhase2Config.class);
		callAndStopOnFailure(OverrideClientWithDadosClient.class);
		callAndStopOnFailure(OverrideScopeWithAllDadosScopes.class);
		callAndStopOnFailure(SetDirectoryInfo.class);
		callAndStopOnFailure(BuildResourcesConfigResourceUrlFromConsentUrl.class);
		super.configureClient();
	}

	@Override
	protected void switchToAlternateClient() {
		callAndStopOnFailure(OverrideClientWithDadosClientThatHasClientSpecificJwks.class);
		callAndStopOnFailure(OverrideScopeWithAllDadosScopes.class);
	}

}
