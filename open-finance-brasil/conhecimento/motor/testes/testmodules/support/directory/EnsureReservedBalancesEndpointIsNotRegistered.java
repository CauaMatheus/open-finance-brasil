package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsureReservedBalancesEndpointIsNotRegistered extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		if (!Boolean.TRUE.equals(env.getBoolean(GetAccountsReservedBalancesEndpointV25n.RESERVED_BALANCES_ENDPOINT_NOT_FOUND))) {
			throw error("You set 'Accounts - Offers Reserved Balances' to False in the test configuration, "
				+ "but the Authorisation Server exposes a reserved-balances endpoint. "
				+ "If you offer reserved balances, set the field to True.");
		}
		logSuccess("Reserved-balances endpoint is not registered, consistent with 'Accounts - Offers Reserved Balances' = False");
		return env;
	}
}