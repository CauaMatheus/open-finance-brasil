package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiReservedBalancesPermissionsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsReservedBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFGroupingEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;

@PublishTestModule(
	testName = "accounts_api_reserved_balances_permissions_v2-5-1",
	displayName = "Validate permissions for reserved balance access V2-5-1",
	summary = """
		Validate when there is no permission to access the reserved balance

		This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

		This test requires the Authorisation Server to have the /reserved-balances endpoint registered. If the field is set to True but no /reserved-balances endpoint is found, the test fails (the field contradicts the registration).

		- Create a Consent with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
		- Expect a 201 success
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Call the GET Accounts V2 API
		- Expect a 200 response - retrieve an accountId
		- Call the GET Accounts Balances V2 API specifying the stored account ID
		- Expect a 403 response
		- Call the GET Accounts Reserved Balances API specifying the stored account ID
		- Expect a 403 response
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
		"resource.brazilCpf",
		"resource.offersReservedBalances",
	}
)
public class AccountsApiReservedBalancesPermissionsTestModuleV2n5n1 extends AbstractAccountsApiReservedBalancesPermissionsTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog);
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnGrouping(OPFGroupingEnum.ACCOUNTS_TRANSACTIONS)
			.addScopes(OPFScopesEnum.ACCOUNTS, OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(CheckOffersReservedBalances.class);
		if (!"true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY))) {
			fireTestSkipped("'Accounts - Offers Reserved Balances' is set to False in the test configuration; "
				+ "this module only applies when the institution offers reserved balances.");
		}
		super.configureClient();
	}

	@Override
	public void cleanup() {
		if (env.getObject("consents_access_token") != null) {
			super.cleanup();
		}
	}

	@Override
	protected void onReservedBalancesEndpointMissing() {
		throw new TestFailureException(getId(),
			"You set 'Accounts - Offers Reserved Balances' to True in the test configuration, "
			+ "but the Authorisation Server does not expose a reserved-balances endpoint. "
			+ "If you do not offer reserved balances, set the field to False.");
	}

	@Override
	protected Class<? extends Condition> getAccountsListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getVersionHeaderValidator() {
		return ValidateVersionHeader2d5d1.class;
	}

	@Override
	protected Class<? extends Condition> getBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getReservedBalancesValidator() {
		return GetAccountsReservedBalancesOASValidatorV2n5n1.class;
	}
}
