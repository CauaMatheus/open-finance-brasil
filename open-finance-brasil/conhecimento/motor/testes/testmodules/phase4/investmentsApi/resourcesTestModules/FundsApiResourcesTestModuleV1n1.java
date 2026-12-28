package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.resourcesTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.resourcesAPI.EnumResourcesType;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1.GetFundsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.resources.v3.GetResourcesOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToFunds;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "funds_api_resources_test-module_v1n1",
	displayName = "funds_api_resources_test-module_v1n1",
	summary = """
		Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

		- Call the POST Consents endpoint with the Funds API Permission Group
		- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
		- Set on the authorization request the scope of the API under test (funds)
		- Redirect the user to authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
		- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
		- Call the GET Resources API
		- Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - FUND - Validate Response Body
		- Call the GET Investments List Endpoint
		- Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
		- Call the DELETE Consents endpoint
		- Expect a 204 without a body
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class FundsApiResourcesTestModuleV1n1 extends AbstractInvestmentsApiResourcesTestModule {

	@Override
	protected Class<? extends Condition> getResourceValidator() {
		return GetResourcesOASValidatorV3.class;
	}

	@Override
	protected AbstractSetInvestmentApi investmentApi() {
		return new SetInvestmentApiToFunds();
	}

	@Override
	protected Class<? extends Condition> apiValidator() {
		return GetFundsListV1n1OASValidator.class;
	}

	@Override
	protected String resourceType() {
		return EnumResourcesType.FUND.name();
	}
	@Override
	protected OPFScopesEnum getScope() {
		return OPFScopesEnum.FUNDS;
	}
	@Override
	protected OPFCategoryEnum getProductCategoryEnum() {
		return OPFCategoryEnum.INVESTMENTS;
	}
}
