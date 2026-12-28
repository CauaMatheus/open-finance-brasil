package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsureReservedBalancesEndpointIsRegistered extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		if (Boolean.TRUE.equals(env.getBoolean(GetAccountsReservedBalancesEndpointV25n.RESERVED_BALANCES_ENDPOINT_NOT_FOUND))) {
			throw error("You set 'Accounts - Offers Reserved Balances' to True in the test configuration, "
				+ "but the Authorisation Server does not expose a reserved-balances endpoint. "
				+ "If you do not offer reserved balances, set the field to False.");
		}
		logSuccess("Reserved-balances endpoint is registered, consistent with 'Accounts - Offers Reserved Balances' = True");
		return env;
	}
}