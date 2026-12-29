package net.openid.conformance.openbanking_brasil.condition;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.FetchServerKeys;
import net.openid.conformance.testmodule.Environment;

public class CachedFetchServerKeys extends FetchServerKeys {

	@Override
	@PreEnvironment(required = "server")
	@PostEnvironment(required = "server_jwks")
	public Environment evaluate(Environment env) {
		if (env.containsObject("server_jwks")) {
			logSuccess("Using cached server JWK set", args("server_jwks", env.getObject("server_jwks")));
			return env;
		}
		return super.evaluate(env);
	}

}
