package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessCreditCardsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalCreditCardsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.creditCards.v1n1.GetBusinessCreditCardsOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.creditCards.v1n1.GetPersonalCreditCardsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-credit-cards_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-credit-cards_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-credit-cards without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-credit-cards without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataCreditCardsAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Credit Cards response", () -> callResourceEndpointAndValidateCnpj(GetPersonalCreditCardsEndpoint.class, GetPersonalCreditCardsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Credit Cards response", () -> callResourceEndpointAndValidateCnpj(GetBusinessCreditCardsEndpoint.class, GetBusinessCreditCardsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
