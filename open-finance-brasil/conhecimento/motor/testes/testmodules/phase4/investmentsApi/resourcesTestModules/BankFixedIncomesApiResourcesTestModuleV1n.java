package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.resourcesTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n4.GetBankFixedIncomesListOASValidatorV1n4;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "bank-fixed-incomes_api_resources_test-module_v1",
    displayName = "bank-fixed-incomes_api_resources_test-module_v1",
    summary = """
        Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

        - Call the POST Consents endpoint with the Bank Fixed Incomes API Permission Group
        - Expect a 201 - Make sure status is on Awaiting Authorisation - Validate Response
        - Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Consents endpoint
        - Expects 200 - Validate response and confirm that the Consent is set to "Authorised"
        - Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
        - Call the GET Resources API
        - Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - BANK_FIXED_INCOME - Validate Response Body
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
public class BankFixedIncomesApiResourcesTestModuleV1n extends AbstractBankFixedIncomesApiResourcesTest {

    @Override
    protected Class<? extends Condition> apiValidator() {
        return GetBankFixedIncomesListOASValidatorV1n4.class;
    }

}
