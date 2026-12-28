package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class GetAccountsReservedBalancesEndpointV25n extends AbstractGetEndpointFromAuthServer {

	public static final String RESERVED_BALANCES_ENDPOINT_NOT_FOUND = "reserved_balances_endpoint_not_found";

	@Override
	@PreEnvironment(required = {"authorisation_server"})
	public Environment evaluate(Environment env) {
		String url = getApiEndpoint(env, "accounts", "^(2\\.[0-9]\\.[0-9])$",
			"^(https:\\/\\/)(.*?)(\\/open-banking\\/accounts\\/v\\d+.*\\/reserved-balances)$");

		if (url == null) {
			env.putBoolean(RESERVED_BALANCES_ENDPOINT_NOT_FOUND, true);
			log("Reserved balances endpoint not found in Authorisation Server registration");
		} else {
			logSuccess("Reserved balances endpoint found", args("url", url));
		}

		return env;
	}
}
