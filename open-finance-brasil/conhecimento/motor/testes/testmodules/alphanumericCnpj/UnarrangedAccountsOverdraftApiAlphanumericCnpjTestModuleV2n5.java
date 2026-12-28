package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.unarrangedAccountsOverdraft;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractCreditOperationsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.PrepareUrlForUnarrangedAccountsOverdraftRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetUnarrangedAccountsOverdraftV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftListV2n5OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "unarranged-accounts-overdraft_api_alphanumeric_cnpj_test-module_v2-5",
	displayName = "unarranged-accounts-overdraft_api_alphanumeric_cnpj_test-module_v2-5",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** the institution responsible for the registration must have an alphanumeric CNPJ containing both letters and numbers.

		- Performs a DCR on the provided authorization server
		- Expects a successful registration granting the requested scopes
		- Create a consent with all credit operations permissions
		- Call GET /unarranged-accounts-overdraft/contracts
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
public class UnarrangedAccountsOverdraftApiAlphanumericCnpjTestModuleV2n5 extends AbstractCreditOperationsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetUnarrangedAccountsOverdraftV2Endpoint.class);
		runInBlock("Validate GET /unarranged-accounts-overdraft/contracts response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForUnarrangedAccountsOverdraftRoot.class,
				GetUnarrangedAccountsOverdraftListV2n5OASValidator.class,
				List.of("$.data[*].companyCnpj")
			)
		);
	}

}