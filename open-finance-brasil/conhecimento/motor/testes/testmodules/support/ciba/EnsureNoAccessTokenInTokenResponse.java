package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureNoAccessTokenInTokenResponse extends AbstractCondition {

	@Override
	@PreEnvironment(required = "token_endpoint_response")
	public Environment evaluate(Environment env) {
		JsonElement accessToken = env.getObject("token_endpoint_response").get("access_token");
		if (accessToken != null && !accessToken.isJsonNull()) {
			throw error("The token endpoint issued an access token for a consent that was rejected",
				args("access_token", accessToken));
		}
		logSuccess("The token endpoint issued no access token");
		return env;
	}
}
