package net.openid.conformance.condition.client;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CreatePortabilityRequestEntityClaims extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_request")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		JsonObject request = env.getObject("resource_request");
		if (request == null || !request.has("data")) {
			throw error("resource_request must contain 'data' field to be signed.");
		}

		env.putObject("resource_request_entity_claims", request);
		logSuccess("Mapped portability request to JWS claims", request);
		return env;
	}
}
