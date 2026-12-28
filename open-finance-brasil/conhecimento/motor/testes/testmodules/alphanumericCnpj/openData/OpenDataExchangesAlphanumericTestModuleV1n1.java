package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.opendata.oasValidators.exchange.v1n1.GetExchangeOnlineRateOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.opendata.oasValidators.exchange.v1n1.GetExchangeVetValueOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetExchangesOnlineRatesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetExchangesVetValuesEndpoint;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-exchanges_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-exchanges_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /online-rates without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /vet-values without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataExchangesAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Exchanges Online Rates response", () -> callResourceEndpointAndValidateCnpj(GetExchangesOnlineRatesEndpoint.class, GetExchangeOnlineRateOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Exchanges Vet Values response", () -> callResourceEndpointAndValidateCnpj(GetExchangesVetValuesEndpoint.class, GetExchangeVetValueOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
