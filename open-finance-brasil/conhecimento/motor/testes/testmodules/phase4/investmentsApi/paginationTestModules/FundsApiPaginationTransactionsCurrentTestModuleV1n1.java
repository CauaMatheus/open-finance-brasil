package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationTestModules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureFundsTransactionsDateIsSetToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlPageSize51;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureNumberOfTotalRecords.EnsureNumberOfTotalRecordsIsAtLeast25FromData;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1.GetFundsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1.GetFundsTransactionsCurrentV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.AddToAndFromTransactionConversionDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestmentTransactionsCurrent;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToFunds;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionConversionDateConditions.SetFromTransactionConversionDateTo6DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionConversionDateConditions.SetToTransactionConversionDateToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "funds_api_pagination-transactions-current_test-module_v1-1",
	displayName = "funds_api_pagination-transactions-current_test-module_v1-1",
	summary = """
		This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

		Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

		- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
		- Set on the authorization request the scope of the API under test (funds)
		- Redirect the user to authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
		- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
		- Call the GET Investments List Endpoint
		- Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
		- Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionConversionDate equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
		- Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
		- Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 51
		- Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D-0
		- Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionConversionDate  equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
		- Expects a 422 response  - Validate the Response_body
		- Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionConversionDate equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
		- Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
		- Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionConversionDate  equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
		- Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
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
public class FundsApiPaginationTransactionsCurrentTestModuleV1n1 extends AbstractInvestmentsApiPaginationTestModule {

	@Override
	protected AbstractSetInvestmentApi setInvestmentsApi() {
		return new SetInvestmentApiToFunds();
	}

	@Override
	protected Class<? extends Condition> investmentsRootValidator() {
		return GetFundsListV1n1OASValidator.class;
	}

	@Override
	protected String endpointName() {
		return "Transactions Current";
	}

	@Override
	protected ResourceBuilder urlPreparingCondition() {
		return new PrepareUrlForFetchingInvestmentTransactionsCurrent();
	}

	@Override
	protected Class<? extends Condition> setFromTransaction() {
		return SetFromTransactionConversionDateTo6DaysAgo.class;
	}

	@Override
	protected Class<? extends Condition> setToTransactionToToday() {
		return SetToTransactionConversionDateToToday.class;
	}

	@Override
	protected Class<? extends Condition> addToAndFromTransactionParametersToProtectedResourceUrl() {
		return AddToAndFromTransactionConversionDateParametersToProtectedResourceUrl.class;
	}

	@Override
	protected Class<? extends Condition> validator() {
		return GetFundsTransactionsCurrentV1n1OASValidator.class;
	}

	@Override
	protected OPFScopesEnum setScope(){
		return OPFScopesEnum.FUNDS;
	}

	@Override
	protected void callWithPageSize51(){
		callAndStopOnFailure(urlPreparingCondition().getClass());
		callAndStopOnFailure(SetProtectedResourceUrlPageSize51.class);
		preCallProtectedResource();
		callAndContinueOnFailure(validator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureNumberOfTotalRecordsIsAtLeast25FromData.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureFundsTransactionsDateIsSetToToday.class, Condition.ConditionResult.FAILURE);
	}
}
