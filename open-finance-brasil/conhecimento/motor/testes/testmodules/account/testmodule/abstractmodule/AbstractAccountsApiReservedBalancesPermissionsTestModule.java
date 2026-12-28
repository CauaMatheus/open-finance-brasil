package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.AccountSelector;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas403;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallProtectedResourceExpectingFailureSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsReservedBalancesEndpointV25n;

public abstract class AbstractAccountsApiReservedBalancesPermissionsTestModule extends AbstractAccountsApiReservedBalancesTestModule {

	protected abstract Class<? extends Condition> getBalancesValidator();
	protected abstract Class<? extends Condition> getReservedBalancesValidator();

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(GetAccountsReservedBalancesEndpointV25n.class);
		if (Boolean.TRUE.equals(env.getBoolean(GetAccountsReservedBalancesEndpointV25n.RESERVED_BALANCES_ENDPOINT_NOT_FOUND))) {
			onReservedBalancesEndpointMissing();
		}
	}

	protected void onReservedBalancesEndpointMissing() {
		fireTestSkipped("No /reserved-balances endpoint found in the Authorisation Server registration. Test requires the Authorisation Server to have the reserved-balances endpoint registered.");
	}

	@Override
	public void cleanup() {
		if (!Boolean.TRUE.equals(env.getBoolean(GetAccountsReservedBalancesEndpointV25n.RESERVED_BALANCES_ENDPOINT_NOT_FOUND))) {
			super.cleanup();
		}
	}

	@Override
	protected void validateResponse() {
		validateAccountsList();
		callAndStopOnFailure(AccountSelector.class);

		runInBlock("Ensure we cannot call the account balances without ACCOUNTS_BALANCES_READ permission", () -> {
			callAndStopOnFailure(PrepareUrlForFetchingAccountBalances.class);
			call(sequence(CallProtectedResourceExpectingFailureSequence.class));
			callAndContinueOnFailure(getBalancesValidator(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureResourceResponseCodeWas403.class);
		});

		runInBlock("Ensure we cannot call the account reserved balances without ACCOUNTS_BALANCES_READ permission", () -> {
			callAndStopOnFailure(PrepareUrlForFetchingAccountReservedBalances.class);
			call(sequence(CallProtectedResourceExpectingFailureSequence.class));
			callAndContinueOnFailure(getReservedBalancesValidator(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureResourceResponseCodeWas403.class);
		});
	}
}
