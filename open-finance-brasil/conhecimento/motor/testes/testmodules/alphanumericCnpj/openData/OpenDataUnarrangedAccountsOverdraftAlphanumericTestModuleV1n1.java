package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessUnarrangedAccountsOverdraftEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalUnarrangedAccountsOverdraftEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountOverdraft.v1n1.GetUnarrangedAccountBusinessOverdraftOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountOverdraft.v1n1.GetUnarrangedAccountPersonalOverdraftOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-unarranged-accounts-overdraft_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-unarranged-accounts-overdraft_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-unarranged-account-overdraft without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-unarranged-account-overdraft without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataUnarrangedAccountsOverdraftAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Unarranged Account Overdraft response", () -> callResourceEndpointAndValidateCnpj(GetPersonalUnarrangedAccountsOverdraftEndpoint.class, GetUnarrangedAccountPersonalOverdraftOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Unarranged Account Overdraft response", () -> callResourceEndpointAndValidateCnpj(GetBusinessUnarrangedAccountsOverdraftEndpoint.class, GetUnarrangedAccountBusinessOverdraftOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
