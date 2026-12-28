package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class LoadOldValues extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {"old_protected_resource_url", "old_resource_endpoint_response","old_fapi_interaction_id"})
	public Environment evaluate(Environment env) {
		env.putString("protected_resource_url", env.getString("old_protected_resource_url"));
		env.putString("resource_endpoint_response", env.getString("old_resource_endpoint_response"));
		env.putString("fapi_interaction_id",env.getString("old_fapi_interaction_id"));

		// Symmetric with SaveOldValues: skip restore when there was no value to save.
		JsonObject headers = env.getObject("old_resource_endpoint_response_headers");
		if (headers != null) {
			env.putObject("resource_endpoint_response_headers", headers);
		}
		JsonObject full = env.getObject("old_resource_endpoint_response_full");
		if (full != null) {
			env.putObject("resource_endpoint_response_full", full);
		}

		log("Loading old environment values");
		return env;
	}
}
