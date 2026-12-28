package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionsTimezoneTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromTransactionDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesListV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesTransactionsV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.CheckAllTransactionsDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.CheckTransactionDateRange;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToVariableIncomes;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo365DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo370DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetToTransactionDateToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "variable-incomes_api_transactions-timezone_test-module_v1-2-1",
    displayName = "variable-incomes_api_transactions-timezone_test-module_v1-2-1",
    summary = """
        Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

        To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

        - Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
        - Expect a 201 - Make sure status is on Awaiting Authorisation - Validate Response Body
        - Set on the authorization request the scope of the API under test (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Consents endpoint
        - Expects 200 - Validate response and confirm that the Consent is set to "Authorised"
        - Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
        - Call the GET Investments List Endpoint
        - Expect a 200 Response - Extract one InvestmentId - Validate the Response_body
        - Call GET Investments Transactions API without any query parameters
        - Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
        - Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0, with D being defined as UTC-3
        - Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
        - Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-370 and toTransactionDate=D+0
        - Expect 422 Unprocessable Entity
        - Call the Delete Consents Endpoints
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
public class VariableIncomesApiTransactionsTimezoneTestModuleV1n21 extends AbstractInvestmentsApiTransactionsTimezoneTestModule {

    @Override
    protected AbstractSetInvestmentApi setInvestmentsApi() {
        return new SetInvestmentApiToVariableIncomes();
    }

    @Override
    protected Class<? extends Condition> investmentsRootValidator() {
        return GetVariableIncomesListV1n21OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsValidator() {
        return GetVariableIncomesTransactionsV1n21OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> setFromTransactionTo365DaysAgo() {
        return SetFromTransactionDateTo365DaysAgo.class;
    }

    @Override
    protected Class<? extends Condition> setFromTransactionTo370DaysAgo() {
        return SetFromTransactionDateTo370DaysAgo.class;
    }

    @Override
    protected Class<? extends Condition> setToTransactionToToday() {
        return SetToTransactionDateToToday.class;
    }

    @Override
    protected Class<? extends Condition> addToAndFromTransactionParametersToProtectedResourceUrl() {
        return AddToAndFromTransactionDateParametersToProtectedResourceUrl.class;
    }

    @Override
    protected Class<? extends Condition> checkTransactionRange() {
        return CheckTransactionDateRange.class;
    }

    @Override
    protected Class<? extends Condition> checkAllDates() {
        return CheckAllTransactionsDates.class;
    }

    @Override
    protected String transactionParameterName() {
        return "TransactionDate";
    }

	@Override
	protected OPFScopesEnum setScope(){
		return OPFScopesEnum.VARIABLE_INCOMES;
	}
}
