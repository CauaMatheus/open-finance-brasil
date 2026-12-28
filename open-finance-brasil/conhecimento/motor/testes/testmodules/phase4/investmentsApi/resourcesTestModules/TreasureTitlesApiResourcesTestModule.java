package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.resourcesTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.resourcesAPI.EnumResourcesType;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.resources.v3.GetResourcesOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n02.GetTreasureTitlesListV1n02OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToTreasureTitles;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "treasure-titles_api_resources_test-module",
    displayName = "treasure-titles_api_resources_test-module",
    summary = """
        Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

        - Call the POST Consents endpoint with the Treasure Titles API Permission Group
        - Expect a 201 - Make sure status is on Awaiting Authorisation - Validate Response
        - Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Consents endpoint
        - Expects 200 - Validate response and confirm that the Consent is set to "Authorised"
        - Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
        - Call the GET Resources API
        - Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - TREASURE_TITLE - Validate Response Body
        - Call the GET Investments List Endpoint
        - Expect a 200 - Validate Response - Make sure that all the fields that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
        - Call the Delete Consents Endpoints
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
public class TreasureTitlesApiResourcesTestModule extends AbstractInvestmentsApiResourcesTestModule {

	@Override
	protected Class<? extends Condition> getResourceValidator() {
		return GetResourcesOASValidatorV3.class;
	}

    @Override
    protected AbstractSetInvestmentApi investmentApi() {
        return new SetInvestmentApiToTreasureTitles();
    }

    @Override
    protected Class<? extends Condition> apiValidator() {
        return GetTreasureTitlesListV1n02OASValidator.class;
    }

    @Override
    protected String resourceType() {
        return EnumResourcesType.TREASURE_TITLE.name();
    }
	@Override
	protected OPFScopesEnum getScope() {
		return OPFScopesEnum.TREASURE_TITLES;
	}
	@Override
	protected OPFCategoryEnum getProductCategoryEnum() {
		return OPFCategoryEnum.INVESTMENTS;
	}
}
