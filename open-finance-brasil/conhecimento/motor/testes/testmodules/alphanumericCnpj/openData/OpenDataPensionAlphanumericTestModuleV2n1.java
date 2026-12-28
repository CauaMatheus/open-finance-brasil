package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPensionRiskCoveragesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPensionSurvivalCoveragesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.pension.v2n1.GetRiskCoveragesOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.pension.v2n1.GetSurvivalCoveragesOASValidatorV2n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-pension_api_alphanumeric_cnpj_test-module_v2-1",
	displayName = "opendata-pension_api_alphanumeric_cnpj_test-module_v2-1",
	summary =
			"""
		- Call GET /risk-coverages without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /survival-coverages without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataPensionAlphanumericTestModuleV2n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Risk Coverages response", () -> callResourceEndpointAndValidateCnpj(GetPensionRiskCoveragesEndpoint.class, GetRiskCoveragesOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Survival Coverages response", () -> callResourceEndpointAndValidateCnpj(GetPensionSurvivalCoveragesEndpoint.class, GetSurvivalCoveragesOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
