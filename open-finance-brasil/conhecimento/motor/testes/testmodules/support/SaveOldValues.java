package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class SaveOldValues extends AbstractCondition {

	@Override
	@PostEnvironment(strings = {"old_protected_resource_url", "old_resource_endpoint_response","old_fapi_interaction_id"})
	public Environment evaluate(Environment env) {

		//Null if it was a consent endpoint call
		env.putString("old_protected_resource_url",
			Optional.ofNullable(env.getString("protected_resource_url")).orElse(""));

		//Null if it was a consent endpoint call
		env.putString("old_resource_endpoint_response",
			Optional.ofNullable(env.getString("resource_endpoint_response")).orElse(""));

		env.putString("old_fapi_interaction_id",
			Optional.ofNullable(env.getString("fapi_interaction_id")).orElse(""));

		// Skip when source is absent: putObject(key, null) removes the key under
		// ConcurrentHashMap semantics, which would trip @PostEnvironment.
		JsonObject headers = env.getObject("resource_endpoint_response_headers");
		if (headers != null) {
			env.putObject("old_resource_endpoint_response_headers", headers);
		}
		JsonObject full = env.getObject("resource_endpoint_response_full");
		if (full != null) {
			env.putObject("old_resource_endpoint_response_full", full);
		}

		log("Saving old environment values");


		return env;
	}
}
