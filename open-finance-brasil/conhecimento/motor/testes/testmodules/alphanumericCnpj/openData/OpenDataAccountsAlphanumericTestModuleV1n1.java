package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessAccountsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalAccountsEndpoint;
import java.util.List;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.accounts.v1n1.GetBusinessAccountsOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.accounts.v1n1.GetPersonalAccountsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "opendata-accounts_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-accounts_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-accounts without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-accounts without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataAccountsAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Accounts response", () -> callResourceEndpointAndValidateCnpj(GetPersonalAccountsEndpoint.class, GetPersonalAccountsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Accounts response", () -> callResourceEndpointAndValidateCnpj(GetBusinessAccountsEndpoint.class, GetBusinessAccountsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
