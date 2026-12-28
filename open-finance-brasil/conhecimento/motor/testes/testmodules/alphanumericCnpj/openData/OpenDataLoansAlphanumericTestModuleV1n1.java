package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessLoansEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalLoansEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.loans.v1n1.GetBusinessLoansOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.loans.v1n1.GetPersonalLoansOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-loans_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-loans_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-loans without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-loans without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataLoansAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Loans response", () -> callResourceEndpointAndValidateCnpj(GetPersonalLoansEndpoint.class, GetPersonalLoansOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Loans response", () -> callResourceEndpointAndValidateCnpj(GetBusinessLoansEndpoint.class, GetBusinessLoansOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
