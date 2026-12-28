package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCapitalizationBondsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.capitalizationBonds.v2n1.GetCapitalizationBondsOASValidatorV2n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-capitalization_api_alphanumeric_cnpj_test-module_v2-1",
	displayName = "opendata-capitalization_api_alphanumeric_cnpj_test-module_v2-1",
	summary =
			"""
		- Call GET /bonds without authentication
		- Expect status 200
		- Validate response — participant/cnpjNumber and society/cnpjNumber fields must return alphanumeric CNPJs
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataCapitalizationAlphanumericTestModuleV2n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Capitalization Bonds response", () -> callResourceEndpointAndValidateCnpj(GetCapitalizationBondsEndpoint.class, GetCapitalizationBondsOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber", "$.data[0].society.cnpjNumber")));
	}
}
