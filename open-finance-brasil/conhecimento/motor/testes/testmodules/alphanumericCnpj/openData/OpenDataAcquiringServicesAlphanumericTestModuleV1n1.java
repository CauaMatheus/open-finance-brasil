package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.opendata.oasValidators.acquiringServices.v1n1.GetAcquiringServicesBusinessOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.opendata.oasValidators.acquiringServices.v1n1.GetAcquiringServicesPersonalOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessAcquiringServicesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalAcquiringServicesEndpoint;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-acquiring-services_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-acquiring-services_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personals without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /businesses without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataAcquiringServicesAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Personal Services response", () -> callResourceEndpointAndValidateCnpj(GetPersonalAcquiringServicesEndpoint.class, GetAcquiringServicesPersonalOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Business Services response", () -> callResourceEndpointAndValidateCnpj(GetBusinessAcquiringServicesEndpoint.class, GetAcquiringServicesBusinessOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
