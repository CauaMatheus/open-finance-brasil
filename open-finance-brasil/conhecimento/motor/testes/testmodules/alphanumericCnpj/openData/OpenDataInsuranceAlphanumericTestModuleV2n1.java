package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalInsuranceEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.personalInsurance.v2n1.GetPersonalInsuranceOASValidatorV2n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-insurance_api_alphanumeric_cnpj_test-module_v2-1",
	displayName = "opendata-insurance_api_alphanumeric_cnpj_test-module_v2-1",
	summary = """
		To run this module the institution must have an alphanumeric CNPJ containing both letters and numbers.

		- Call GET /personals without authentication
		- Expect status 200
		- Validate response — participant/cnpjNumber and society/cnpjNumber fields must return alphanumeric CNPJs
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataInsuranceAlphanumericTestModuleV2n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Personal Insurance response", () -> callResourceEndpointAndValidateCnpj(GetPersonalInsuranceEndpoint.class, GetPersonalInsuranceOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber", "$.data[0].society.cnpjNumber")));
	}
}
