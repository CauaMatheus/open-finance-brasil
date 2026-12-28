package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.coreTestModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromTransactionDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitleBalancesV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitleIdentificationV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesTransactionsCurrentV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1.GetTreasureTitlesTransactionsV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.AbstractSetInvestmentApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToTreasureTitles;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo360DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetFromTransactionDateTo6DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.transactionDateConditions.SetToTransactionDateToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
    testName = "treasure-titles_api_core_test-module_v1-1",
    displayName = "treasure-titles_api_core_test-module_v1-1",
    summary = """
    	Test will call all of the endpoints of the Treasure Titles Investments API, confirming that they return the expected response_body, as defined on the swaggers

    	- Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
    	- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
    	- Set on the authorization request the scope of the API under test (treasure-titles)
    	- Redirect the user to authorize the Consent - Expect a successful redirect
    	- Call the GET Consents endpoint
    	- Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
    	- Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
    	- Call the GET Investments List Endpoint
    	- Expects a 200 response - Validate the Response_body - Extract one of the shared investment products - and validate the presence of the x-v header with version 1.1.0
    	- Call the GET Investments Identification endpoint with the extracted investmentId
    	- Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
    	- Call the GET Investments Balance endpoint with the extracted investmentId
    	- Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
    	- Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionDate equal D-360 and toTransactionDate equal to D+0
    	- Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
    	- Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0
    	- Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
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
public class TreasureTitlesApiCoreTestModuleV1n1 extends AbstractInvestmentsApiCoreTestModule {

	@Override
	protected boolean shouldValidateHeader() {
		return true;
	}

    @Override
    protected AbstractSetInvestmentApi setInvestmentsApi() {
        return new SetInvestmentApiToTreasureTitles();
    }

    @Override
    protected Class<? extends Condition> investmentsRootValidator() {
        return GetTreasureTitlesListV1n1OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> investmentsIdentificationValidator() {
        return GetTreasureTitleIdentificationV1n1OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> investmentsBalancesValidator() {
        return GetTreasureTitleBalancesV1n1OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsValidator() {
        return GetTreasureTitlesTransactionsV1n1OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsCurrentValidator() {
        return GetTreasureTitlesTransactionsCurrentV1n1OASValidator.class;
    }

    @Override
    protected Class<? extends Condition> setToTransactionToToday() {
        return SetToTransactionDateToToday.class;
    }

    @Override
    protected Class<? extends Condition> setFromTransactionTo360DaysAgo() {
        return SetFromTransactionDateTo360DaysAgo.class;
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
	protected OPFScopesEnum setScope(){
		return OPFScopesEnum.TREASURE_TITLES;
	}
}
