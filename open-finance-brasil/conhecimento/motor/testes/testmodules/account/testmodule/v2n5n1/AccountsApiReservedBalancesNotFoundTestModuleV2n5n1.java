package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiReservedBalancesTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d1;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureReservedBalancesEndpointIsNotRegistered;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsReservedBalancesEndpointV25n;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas404;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsReservedBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFGroupingEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallProtectedResourceExpectingFailureSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "accounts_api_reserved_balances_not_found_v2-5-1",
	displayName = "Validate reserved balances not found V2-5-1",
	summary = """
		Validates the 404 response when the institution does not offer reserved balances.

		This module runs only when 'Accounts - Offers Reserved Balances' is set to False in the test configuration; when set to True it is skipped.

		- If the Authorisation Server exposes a reserved-balances endpoint, the test fails immediately at discovery (the field contradicts the registration)
		- Otherwise, create a Consent with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Call the GET /accounts endpoint, expect 200 and retrieve all accountIds
		- Call GET /accounts/{accountId}/reserved-balances for each accountId and expect a 404 Not Found on each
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
public class AccountsApiReservedBalancesNotFoundTestModuleV2n5n1 extends AbstractAccountsApiReservedBalancesTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog);
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnGrouping(OPFGroupingEnum.ACCOUNTS_BALANCES)
			.addScopes(OPFScopesEnum.ACCOUNTS, OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(CheckOffersReservedBalances.class);
		if ("true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY))) {
			fireTestSkipped("'Accounts - Offers Reserved Balances' is set to True in the test configuration; "
				+ "this module only applies when the institution does not offer reserved balances.");
		}
		super.configureClient();
		callAndStopOnFailure(GetAccountsReservedBalancesEndpointV25n.class);
		callAndStopOnFailure(EnsureReservedBalancesEndpointIsNotRegistered.class);
	}

	@Override
	public void cleanup() {
		if (env.getObject("consents_access_token") != null) {
			super.cleanup();
		}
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
	protected void validateResponse() {
		validateAccountsList();

		JsonArray accountIds = extractAllAccountIds();
		for (JsonElement accountIdElem : accountIds) {
			String accountId = OIDFJSON.getString(accountIdElem);
			env.putString("accountId", accountId);
			runInBlock("Expect 404 on reserved-balances for account " + accountId, () -> {
				callAndStopOnFailure(PrepareUrlForFetchingAccountReservedBalances.class);
				call(sequence(CallProtectedResourceExpectingFailureSequence.class));
				callAndStopOnFailure(EnsureResourceResponseCodeWas404.class);
				callAndContinueOnFailure(GetAccountsReservedBalancesOASValidatorV2n5n1.class, Condition.ConditionResult.FAILURE);
			});
		}
	}
}
