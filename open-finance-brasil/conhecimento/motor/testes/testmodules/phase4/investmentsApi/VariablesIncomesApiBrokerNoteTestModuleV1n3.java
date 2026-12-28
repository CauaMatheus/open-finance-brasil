package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n3.GetVariableIncomeBrokerNotesV1n3OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n3.GetVariableIncomesListV1n3OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "variable-incomes_api_broker-note_test-module_v1-3-0",
    displayName = "variable-incomes_api_broker-note_test-module_v1-3-0",
    summary = """
    	Test that the institution has correctly implemented the Broker Notes endpoint.

    	- Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
    	- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
    	- Set on the authorization request the scope of the API under test (variable-incomes)
    	- Redirect the user to authorize the Consent - Expect a successful redirect
    	- Call the GET Consents endpoint
    	- Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
    	- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
    	- Call the GET Investments List Endpoint
    	- Expect a 200 Response - Validate Response_body - Extract one investmentId
    	- Call the GET Investments Transactions Endpoint  with the Extracted investmentId - Send page-size=1000 - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
    	- Expect a 200 Response - Validate all fields of the API - Make sure the field "brokerNoteId" is returned for at least one of the transactions - Extract the brokerNoteId
    	- Call the GET Broker Note Details Endpoint with the extracted investmentId and the extracted brokerNoteId
    	- Expect a 200 Response - Validate all fields of the API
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
public class VariablesIncomesApiBrokerNoteTestModuleV1n3 extends VariablesIncomesApiBrokerNoteTestModule {

    @Override
    protected Class<? extends Condition> investmentsRootValidator() {
		return GetVariableIncomesListV1n3OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> investmentsBrokerNoteValidator() {
		return GetVariableIncomeBrokerNotesV1n3OASValidator.class;
	}
}
