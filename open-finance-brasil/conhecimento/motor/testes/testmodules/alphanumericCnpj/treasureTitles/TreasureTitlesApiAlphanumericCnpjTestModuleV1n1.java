package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.treasureTitles;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractInvestmentsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsV1FromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestmentsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToTreasureTitles;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "treasure-titles_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "treasure-titles_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** the institution responsible for the registration must have an alphanumeric CNPJ containing both letters and numbers.

		- Performs a DCR on the provided authorization server
		- Expects a successful registration granting the requested scopes
		- Create a consent with all investment permissions
		- Call GET /treasure-titles/investments
		- Expect status 200
		- Validate response — at least one record must return companyCnpj with an alphanumeric CNPJ
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class TreasureTitlesApiAlphanumericCnpjTestModuleV1n1 extends AbstractInvestmentsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		callAndStopOnFailure(SetInvestmentApiToTreasureTitles.class);
		resolveResourceUrlFromRegisteredEndpoint(GetInvestmentsV1FromAuthServer.class);
		runInBlock("Validate GET /treasure-titles/investments response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForFetchingInvestmentsRoot.class,
				GetTreasureTitlesListV1n1OASValidator.class,
				List.of("$.data[*].companyCnpj")
			)
		);
	}

}