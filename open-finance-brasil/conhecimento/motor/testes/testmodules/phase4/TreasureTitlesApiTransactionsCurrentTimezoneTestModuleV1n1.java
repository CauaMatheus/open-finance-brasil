package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionCurrentTimezoneTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesTransactionsCurrentV1n1OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "treasure-title_api_transactions-current-timezone_test-module_v1n1",
	displayName = "treasure-title_api_transactions-current-timezone_test-module_v1n1",
	summary = """
		Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

		To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

		- Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
		- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
		- Set on the authorization request the scope of the API under test (treasure-titles)
		- Redirect the user to authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
		- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
		- Call the GET Investments List Endpoint
		- Expect a 200 Response - Extract one investmentId - Validate the Response_body
		- Call GET Investments Transactions-Current API without any query parameters
		- Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
		- Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0, with D being defined as UTC-3
		- Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
		- Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-7 and toTransactionDate=D+0
		- Expect 422 Unprocessable Entity
		- Call the DELETE Consents endpoint
		- Expect a 204 without a body
		- Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary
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
public class TreasureTitlesApiTransactionsCurrentTimezoneTestModuleV1n1 extends TreasureTitlesApiTransactionsCurrentTimezoneTestModule {

	@Override
	protected Class<? extends Condition> investmentsRootValidator() {
		return GetTreasureTitlesListV1n1OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> investmentsTransactionsValidator() {
		return GetTreasureTitlesTransactionsCurrentV1n1OASValidator.class;
	}
}
