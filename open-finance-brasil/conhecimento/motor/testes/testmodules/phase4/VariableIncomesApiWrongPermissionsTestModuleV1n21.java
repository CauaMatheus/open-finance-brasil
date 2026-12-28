package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.wrongPermissionsTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesListV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToVariableIncomes;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "variable-incomes_api_wrong-permissions_test-module_v1-2-1",
    displayName = "variable-incomes_api_wrong-permissions_test-module_v1-2-1",
    summary = """
        Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

        (1) - Happy path to obtain an InvestmentId

        - Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
        - Expect a 201 - Validate Response and confirm status is on Awaiting Authorisation
        - Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Consents endpoint
        - Expects 200 - Validate response and confirm that the Consent is set to "Authorised"
        - Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
        - Call the GET Investments List Endpoint
        - Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
        - Call the Delete Consents Endpoints
        - Expect a 204 without a body
        - (2) - Unhappy, making sure access is not granted without proper permission group
        - Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
        - Expects a success 200 - Validate response
        - Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Investments List Endpoint
        - Expects a 403 response
        - Call the GET Investments Identification endpoint with the extracted investmentID
        - Expects a 403 response
        - Call the GET Investments Balance endpoint with the extracted investmentID
        - Expects a 403 response
        - Call the GET Investments Transactions endpoint with the extracted investmentID
        - Expects a 403 response
        - Call the GET Investments Transactions-Current endpoint with the extracted investmentID
        - Expects a 403 response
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
        "resource.brazilCpf",
        "resource.brazilCnpj"
    }
)
public class VariableIncomesApiWrongPermissionsTestModuleV1n21 extends AbstractInvestmentsApiWrongPermissionsTestModule {

    @Override
    protected AbstractSetInvestmentApi investmentApi() {
        return new SetInvestmentApiToVariableIncomes();
    }

    @Override
    protected Class<? extends Condition> apiValidator() {
        return GetVariableIncomesListV1n21OASValidator.class;
    }

	@Override
	protected OPFScopesEnum setScope(){
		return OPFScopesEnum.VARIABLE_INCOMES;
	}
}
