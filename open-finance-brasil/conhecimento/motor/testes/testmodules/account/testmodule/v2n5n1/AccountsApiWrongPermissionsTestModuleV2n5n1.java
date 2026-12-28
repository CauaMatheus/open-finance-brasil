package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiWrongPermissionsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsIdentificationOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsLimitsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "accounts_api_wrong-permissions_test-module_v2-5-1",
	displayName = "Ensures API resource cannot be called with wrong permissions V2-5-1",
	summary = """
		Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

		- Creates a Consent with the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_TRANSACTIONS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ")
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Accounts API V2-5-1
		- Expects a 200 response
		- Calls GET Accounts API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Calls GET Accounts Balances API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Calls GET Accounts Limits API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Calls GET Accounts Transactions API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Creates a Consent with the customer business and personal permissions group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Accounts API V2-5-1
		- Expects a 403 response
		- Calls GET Accounts API V2-5-1 specifying an account ID
		- Expects a 403 response
		- Calls GET Accounts Balances API V2-5-1 specifying an account ID
		- Expects a 403 response
		- Calls GET Accounts Limits API V2-5-1 specifying an account ID
		- Expects a 403 response
		- Calls GET Accounts Transactions API V2-5-1 specifying an account ID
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
public class AccountsApiWrongPermissionsTestModuleV2n5n1 extends AbstractAccountsApiWrongPermissionsTestModule {

	@Override
	protected Class<? extends OpenApiValidator> getAccountListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountIdentificationValidator() {
		return GetAccountsIdentificationOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountLimitsValidator() {
		return GetAccountsLimitsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountTransactionValidator() {
		return GetAccountTransactionsOASValidatorV2n5n1.class;
	}
}
