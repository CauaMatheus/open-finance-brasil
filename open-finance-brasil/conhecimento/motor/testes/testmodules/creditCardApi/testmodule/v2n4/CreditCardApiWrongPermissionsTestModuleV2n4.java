package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule.AbstractCreditCardApiWrongPermissionsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsBillsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsBillsTransactionsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsIdentificationOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsLimitsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsOASValidatorV2n4;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-cards_api_wrong-permissions_test-module_v2-4",
	displayName = "Ensures API resource cannot be called with wrong permissions",
	summary = """
		Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

		- Create a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Credit Cards Accounts API V2
		- Expects a 200 response
		- Calls GET Credit Cards Transactions API V2 with AccountID specified
		- Expects a 200 response
		- Calls GET Credit Cards Accounts Limits API V2 with AccountID specified
		- Expects a 200 response
		- Calls GET Credit Cards Accounts Transactions API V2 with AccountID specified
		- Expects a 200 response
		- Calls GET Credit Cards Accounts Bills API V2 with AccountID specified
		- Expects a 200 response
		- Calls GET Credit Cards Accounts Bills Transactions API V2 with AccountID specified
		- Expects a 200 response
		- Creates a Consent with customer business and customer personal API resources ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Credit Cards Accounts API
		- Expects a 403 response
		- Calls GET Credit Cards Accounts API with AccountID V2 specified
		- Expects a 403 response
		- Calls GET Credit Cards Accounts Limits API with AccountID V2 specified
		- Expects a 403 response
		- Calls GET Credit Cards Accounts Transactions API with AccountID V2 specified
		- Expects a 403 response
		- Calls GET Credit Cards Accounts Bills API with AccountID V2 specified
		- Expects a 403 response
		- Calls GET Credit Cards Accounts Bills Transactions API with AccountID V2 specified
		- Expects a 403 response
		""",
	profile = OBBProfile.OBB_PROFILE,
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
public class CreditCardApiWrongPermissionsTestModuleV2n4 extends AbstractCreditCardApiWrongPermissionsTestModule {
	@Override
	protected Class<? extends Condition> getCardBillsTransactionsValidator() {
		return GetCreditCardAccountsBillsTransactionsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardBillsValidator() {
		return GetCreditCardAccountsBillsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardIdentificationValidator() {
		return GetCreditCardAccountsIdentificationOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsLimitsValidator() {
		return GetCreditCardAccountsLimitsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsTransactionsValidator() {
		return GetCreditCardAccountsTransactionsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsListValidator() {
		return GetCreditCardAccountsListOASValidatorV2n4.class;
	}
}

