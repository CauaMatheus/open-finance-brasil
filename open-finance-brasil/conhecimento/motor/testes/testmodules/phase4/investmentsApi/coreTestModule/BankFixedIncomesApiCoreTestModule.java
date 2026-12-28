package net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.coreTestModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1.GetBankFixedIncomesBalancesOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1.GetBankFixedIncomesIdentificationOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1.GetBankFixedIncomesListOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1.GetBankFixedIncomesTransactionsCurrentOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1.GetBankFixedIncomesTransactionsOASValidatorV1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "bank-fixed-incomes_api_core_test-module",
    displayName = "bank-fixed-incomes_api_core_test-module",
    summary = """
        Test will call all of the endpoints of the Bank Fixed Incomes Investments API, confirming that they return the expected response_body, as defined on the swaggers

        - Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
        - Expect a 201 - Make sure status is on Awaiting Authorisation - Validate Response Body
        - Set on the the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles funds variable-incomes credit-fixed-incomes bank-fixed-incomes)
        - Redirect the user to Authorize the Consent - Expect a successful redirect
        - Call the GET Consents endpoint
        - Expects 200 - Validate response and confirm that the Consent is set to "Authorised"
        - Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
        - Call the GET Investments List Endpoint
        - Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
        - Call the GET Investments Identification endpoint with the extracted investmentID
        - Expects a 200 response - Validate the Response_body
        - Call the GET Investments Balance endpoint with the extracted investmentID
        - Expects a 200 response - Validate the Response_body
        - Call the GET Investments Transactions endpoint with the extracted investmentID - Send query Params fromTransactionDate equal D+0 and toTransactionDate equal to D+360
        - Expects a 200 response - Validate the Response_body
        - Call the GET Investments Transactions-Current endpoint with the extracted investmentID. Send query Params fromTransactionDate equal D+0 and toTransactionDate equal to D+6
        - Expects a 200 response - Validate the Response_body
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
public class BankFixedIncomesApiCoreTestModule extends AbstractBankFixedIncomesApiCoreTest {

    @Override
    protected Class<? extends Condition> investmentsRootValidator() {
        return GetBankFixedIncomesListOASValidatorV1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsIdentificationValidator() {
        return GetBankFixedIncomesIdentificationOASValidatorV1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsBalancesValidator() {
        return GetBankFixedIncomesBalancesOASValidatorV1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsValidator() {
        return GetBankFixedIncomesTransactionsOASValidatorV1.class;
    }

    @Override
    protected Class<? extends Condition> investmentsTransactionsCurrentValidator() {
        return GetBankFixedIncomesTransactionsCurrentOASValidatorV1.class;
    }

}
