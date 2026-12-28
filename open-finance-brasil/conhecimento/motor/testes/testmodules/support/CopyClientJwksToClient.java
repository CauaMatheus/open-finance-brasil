package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CopyClientJwksToClient extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"client_jwks", "client"})
	public Environment evaluate(Environment env) {
		JsonObject clientJwks = env.getObject("client_jwks");
		JsonObject client = env.getObject("client");
		client.add("org_jwks", clientJwks);
		logSuccess("JWKS copied successfully", client);
		env.putObject("client", client);
		return env;
	}
}
