package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public class ExtractRefreshTokenFromConfig extends AbstractCondition {

	@Override
	@PostEnvironment(strings = { "refresh_token" })
	public Environment evaluate(Environment env) {
		String refreshToken = env.getString("config", "refresh_token");
		if (refreshToken == null || refreshToken.isEmpty()) {
			throw error("Refresh token is not set in the configuration");
		}
		env.putString("refresh_token", refreshToken);

		return env;
	}
}
