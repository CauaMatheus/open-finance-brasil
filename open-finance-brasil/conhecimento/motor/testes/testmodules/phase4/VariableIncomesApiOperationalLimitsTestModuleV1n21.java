package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.OperationalLimitsTestModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromTransactionDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomeBrokerNotesV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomeIdentificationV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesBalancesV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesListV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesTransactionsCurrentV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n21.GetVariableIncomesTransactionsV1n21OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToVariableIncomes;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo365DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo6DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetToTransactionDateToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "variable-incomes_api_operational-limits_test-module_v1-2-1",
	displayName = "variable-incomes_api_operational-limits_test-module_v1-2-1",
	summary = """
		Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.

		Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

		Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all successful the validations done on the endpoints due to the high number of requests, however all failures will be provided.

		- Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
		- Expect a 201 - Make sure status is on Awaiting Authorisation - Validate Response Body
		- Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint, confirm that the Consent is set to "Authorised" - Expects 200 and Validate Response Body
		- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
		- Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
		- Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0 - Expect a 200 Response
		- Call the GET Investments Transactions endpoint with the self Link URI 1 times - Expect a 200 Response - In the last call, ensure a next link is present and extract it
		- Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
		- Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
		- Call the GET Investments Balances Endpoint 30 times with the Extracted Investment ID - Expect a 200 Response all times
		- Call the GET Investments Transactions-Current Endpoint 30 times with the Extracted Investment ID - Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0 - Expect a 200 Response all times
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
public class VariableIncomesApiOperationalLimitsTestModuleV1n21 extends AbstractInvestmentsApiOperationalLimitsTestModule {
	@Override
	protected OPFScopesEnum setScope() {
		return OPFScopesEnum.VARIABLE_INCOMES;
	}

	@Override
	protected int getInvestmentsBalancesNumberOfExecutions() {
		return 30;
	}

	@Override
	protected int getInvestmentsTransactionsCurrentNumberOfExecutions() {
		return 30;
	}

	@Override
	protected boolean isVariableIncome() {
		return true;
	}


	@Override
	protected AbstractSetInvestmentApi setInvestmentsApi() {
		return new SetInvestmentApiToVariableIncomes();
	}

	@Override
	protected void investmentsRootValidator() {
		callAndContinueOnFailure(GetVariableIncomesListV1n21OASValidator.class,Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void investmentTransactionsValidator() {
		callAndContinueOnFailure(GetVariableIncomesTransactionsV1n21OASValidator.class,Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void investmentTransactionsCurrentValidator() {
		callAndContinueOnFailure(GetVariableIncomesTransactionsCurrentV1n21OASValidator.class,Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void investmentIdentificationValidator() {
		callAndContinueOnFailure(GetVariableIncomeIdentificationV1n21OASValidator.class,Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void investmentBalancesValidator() {
		callAndContinueOnFailure(GetVariableIncomesBalancesV1n21OASValidator.class,Condition.ConditionResult.FAILURE);
	}

	@Override
	protected Class<? extends Condition> setToTransactionToToday() {
		return SetToTransactionDateToToday.class;
	}

	@Override
	protected Class<? extends Condition> setFromTransactionTo365DaysAgo() {
		return SetFromTransactionDateTo365DaysAgo.class;
	}

	@Override
	protected Class<? extends Condition> setFromTransactionTo6DaysAgo() {
		return SetFromTransactionDateTo6DaysAgo.class;
	}

	@Override
	protected Class<? extends Condition> addToAndFromTransactionParametersToProtectedResourceUrl() {
		return AddToAndFromTransactionDateParametersToProtectedResourceUrl.class;
	}

	@Override
	protected Class<? extends Condition> getInvestmentsBrokerNoteValidator() {
		return GetVariableIncomeBrokerNotesV1n21OASValidator.class;
	}

	@Override
	protected int getInvestmentsIdentificationNumberOfExecutions() {
		return 8;
	}

	@Override
	protected int getInvestmentsTransactionsNumberOfExecutions() {
		return 10;
	}

	@Override
	protected void performInvestmentsTransactionsOperationalLimitsSteps() {
		performInvestmentsTransactionsOperationalLimitsUpdatedSteps();
	}

}
