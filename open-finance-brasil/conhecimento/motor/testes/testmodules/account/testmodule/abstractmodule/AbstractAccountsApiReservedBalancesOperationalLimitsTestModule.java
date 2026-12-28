package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.resourcesAPI.EnumResourcesType;
import net.openid.conformance.openbanking_brasil.testmodules.ExtractSpecifiedResourceApiAccountIdsFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractHasReservedBalanceFlag;
import net.openid.conformance.openbanking_brasil.testmodules.support.FetchSpecifiedNumberOfExtractedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.OperationalLimitsToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFGroupingEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.openbanking_brasil.testmodules.v2.operationalLimits.AbstractOperationalLimitsTestModule;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractAccountsApiReservedBalancesOperationalLimitsTestModule extends AbstractOperationalLimitsTestModule {

	private static final String API_RESOURCE_ID = "accountId";

	protected abstract Class<? extends Condition> getAccountsListValidator();

	protected abstract Class<? extends Condition> getAccountsBalancesValidator();

	protected abstract Class<? extends Condition> getReservedBalancesValidator();

	protected abstract void validateVersionHeader();

	protected void configureScopes() {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog);
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnGrouping(OPFGroupingEnum.ACCOUNTS_BALANCES)
			.addScopes(OPFScopesEnum.ACCOUNTS, OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void configureClient() {
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(sequenceOf(
			condition(GetAccountsV2Endpoint.class),
			condition(GetConsentV3Endpoint.class)
		)));
		super.configureClient();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		env.putString("api_type", EnumResourcesType.ACCOUNT.name());
		callAndContinueOnFailure(ExtractSpecifiedResourceApiAccountIdsFromConfig.class, Condition.ConditionResult.INFO);
		configureScopes();
		callAndContinueOnFailure(OperationalLimitsToConsentRequest.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void requestProtectedResource() {
		String accountId = findAccountWithReservedBalance();
		if (accountId == null) {
			onNoReservedBalanceAccount();
			return;
		}

		env.putString(API_RESOURCE_ID, accountId);
		callAndStopOnFailure(PrepareUrlForFetchingAccountReservedBalances.class);

		for (int i = 0; i < 420; i++) {
			preCallProtectedResource(String.format("[%d] Fetching reserved balances", i + 1));
			if (i == 0) {
				runInLoggingBlock(() -> runInBlock("Validate Reserved Balances Response", () -> {
					callAndContinueOnFailure(getReservedBalancesValidator(), Condition.ConditionResult.FAILURE);
					validateVersionHeader();
				}));
			}
		}

		makeOverOlCall("Reserved Balances");
		enableLogging();
	}

	@Override
	protected void validateResponse() {
	}

	protected void onNoReservedBalanceAccount() {
		fireTestSkipped("No account with hasReservedBalance=true found. Test requires at least one account with reserved balance.");
	}

	private String findAccountWithReservedBalance() {
		JsonArray fetchedApiIds = env.getObject("fetched_api_ids").getAsJsonArray("fetchedApiIds");

		if (fetchedApiIds.isEmpty()) {
			preCallProtectedResource("Fetching Accounts");

			runInBlock("Validating Accounts response", () -> {
				callAndStopOnFailure(getAccountsListValidator());

				env.putString("apiIdName", API_RESOURCE_ID);
				callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

				env.putInteger("number_of_ids_to_fetch", 1);
				callAndStopOnFailure(FetchSpecifiedNumberOfExtractedApiIds.class);
			});

			fetchedApiIds = env.getObject("fetched_api_ids").getAsJsonArray("fetchedApiIds");
		}

		JsonArray allAccountIds = env.getObject("extracted_api_ids") != null
			? env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds")
			: fetchedApiIds;

		for (JsonElement accountIdElem : allAccountIds) {
			String accountId = OIDFJSON.getString(accountIdElem);
			env.putString(API_RESOURCE_ID, accountId);

			callAndStopOnFailure(PrepareUrlForFetchingAccountBalances.class);
			preCallProtectedResource("Fetch Account balances for " + accountId);

			runInLoggingBlock(() -> runInBlock("Validate Balances Response", () ->
				callAndContinueOnFailure(getAccountsBalancesValidator(), Condition.ConditionResult.FAILURE)));

			callAndStopOnFailure(ExtractHasReservedBalanceFlag.class);
			String hasReservedBalance = env.getString("hasReservedBalance");

			if ("true".equals(hasReservedBalance)) {
				return accountId;
			}
		}

		return null;
	}
}
