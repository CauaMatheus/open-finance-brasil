package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import com.google.gson.JsonArray;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountReservedBalances;

public abstract class AbstractAccountsApiReservedBalancesCoreTestModule extends AbstractAccountsApiReservedBalancesTestModule {

	protected abstract Class<? extends Condition> getReservedBalancesValidator();

	protected boolean getTargetReservedBalanceFlag() {
		return true;
	}

	protected void validateVersionHeader() {
	}

	protected void validateReservedBalancesPayload() {
	}

	@Override
	protected void validateResponse() {
		validateAccountsList();

		JsonArray accountIds = extractAllAccountIds();
		boolean targetFlag = getTargetReservedBalanceFlag();

		String accountId = findAccountByReservedBalanceFlag(accountIds, targetFlag);
		if (accountId == null) {
			onNoReservedBalanceAccount(String.valueOf(targetFlag));
			return;
		}

		runInBlock("Test reserved balances for account with hasReservedBalance=" + targetFlag, () -> {
			fetchAndValidateReservedBalances(accountId);
			validateReservedBalancesPayload();
		});
	}

	protected void onNoReservedBalanceAccount(String targetValue) {
		fireTestSkipped("No account with hasReservedBalance=" + targetValue + " found. "
			+ "Test requires at least one account with hasReservedBalance=" + targetValue + ".");
	}

	protected void fetchAndValidateReservedBalances(String accountId) {
		env.putString("accountId", accountId);
		callAndStopOnFailure(PrepareUrlForFetchingAccountReservedBalances.class);
		preCallProtectedResource("Fetch Reserved Balances");
		callAndContinueOnFailure(getReservedBalancesValidator(), Condition.ConditionResult.FAILURE);
		validateVersionHeader();
	}
}
