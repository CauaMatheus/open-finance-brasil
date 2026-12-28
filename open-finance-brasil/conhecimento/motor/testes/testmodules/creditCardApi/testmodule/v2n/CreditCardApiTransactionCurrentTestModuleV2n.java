package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule.AbstractCreditCardApiTransactionCurrentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsOASValidatorV2;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "credit-cards_api_transactions-current_test-module_v2-1",
	displayName = "Test that the server has correctly implemented the current transactions resource",
	summary = """
		Test that the server has correctly implemented the current transactions resource

		- Creates a consent with only Credit Cards permissions
		- Expect - 201 code and successful redirect
		- Using the consent created, call the Credit Cards API
		- Call the GET Credit Cards Accounts API V2
		- Expect OK 200 - Validate all fields of the API - Fetch the first returned account ids to be used on the transactions API Call
		- Call the GET Current Credit Cards Transactions API V2
		- Expect OK 200 - Validate all fields of the API - Make sure if one transaction is found it has today’s date on it
		- Call the GET Current Credit Cards Transactions API V2, send query parameters fromTransactionDate and toTransactionDate using the max 7 day period
		- Expect OK 200 - Validate all fields of the API - Make sure if transactions are found that none of them are more than 1 week older
		- Call the GET Current Credit Cards Transactions API V2, send query parameters fromTransactionDate and toTransactionDate using a period that is not over the expected valid period
		- Expect 422 Unprocessable Entity
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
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
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class CreditCardApiTransactionCurrentTestModuleV2n extends AbstractCreditCardApiTransactionCurrentTestModule {

	@Override
	protected Class<? extends Condition> getCardAccountsListValidator() {
		return GetCreditCardAccountsListOASValidatorV2.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsTransactionsValidator() {
		return GetCreditCardAccountsTransactionsOASValidatorV2.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n2.class;
	}
}
