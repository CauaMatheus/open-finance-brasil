package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;

public class ExtractAuthorizationEndpointResponseFromCallback extends AbstractCondition {

	public static final String RESPONSE_KEY = "authorization_endpoint_response";

	@Override
	@PostEnvironment(required = RESPONSE_KEY)
	public Environment evaluate(Environment env) {

		JsonObject merged = new JsonObject();

		JsonObject fragment = env.getObject("callback_params");
		JsonObject query = env.getObject("callback_query_params");

		if (fragment == null && query == null) {
			throw error("Neither a URL fragment nor a URL query was captured from the authorization callback");
		}

		copyInto(merged, fragment);
		copyInto(merged, query);

		if (merged.size() == 0) {
			throw error("The authorization callback carried no parameters");
		}

		env.putObject(RESPONSE_KEY, merged);

		logSuccess("Built the authorization endpoint response from the callback parameters",
			args(RESPONSE_KEY, merged));

		return env;
	}

	private void copyInto(JsonObject target, JsonObject source) {
		if (source == null) {
			return;
		}
		for (Map.Entry<String, JsonElement> entry : source.entrySet()) {
			target.add(entry.getKey(), entry.getValue());
		}
	}

}
