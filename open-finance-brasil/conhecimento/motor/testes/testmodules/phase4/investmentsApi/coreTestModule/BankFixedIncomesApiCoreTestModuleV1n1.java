package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.coreTestModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesBalancesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesListOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesTransactionsCurrentOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesTransactionsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "bank-fixed-incomes_api_core_test-module_v1-1",
    displayName = "bank-fixed-incomes_api_core_test-module_v1-1",
    summary = """
    	Test will call all of the endpoints of the Bank Fixed Incomes Investments API, confirming that they return the expected response_body, as defined on the swaggers

    	- Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
    	- Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
    	- Set on the authorization request the scope of the API under test (bank-fixed-incomes)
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
public class BankFixedIncomesApiCoreTestModuleV1n1 extends AbstractBankFixedIncomesApiCoreTest {

    @Override
    protected Class<? extends Condition> investmentsRootValidator() {
        return GetBankFixedIncomesListOASValidatorV1n1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsIdentificationValidator() {
        return GetBankFixedIncomesIdentificationOASValidatorV1n1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsBalancesValidator() {
        return GetBankFixedIncomesBalancesOASValidatorV1n1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsValidator() {
        return GetBankFixedIncomesTransactionsOASValidatorV1n1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsCurrentValidator() {
        return GetBankFixedIncomesTransactionsCurrentOASValidatorV1n1.class;
    }

	@Override
	protected boolean shouldValidateHeader() {
		return true;
	}
}
