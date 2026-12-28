package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessFinancingsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalFinancingsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.productsNServices.financings.v1n1.GetBusinessFinancingsOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.productsNServices.financings.v1n1.GetPersonalFinancingsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-financings_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-financings_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-financings without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-financings without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataFinancingsAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Financings response", () -> callResourceEndpointAndValidateCnpj(GetPersonalFinancingsEndpoint.class, GetPersonalFinancingsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Financings response", () -> callResourceEndpointAndValidateCnpj(GetBusinessFinancingsEndpoint.class, GetBusinessFinancingsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
