package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.LinkedHashSet;
import java.util.Set;

public class CheckRedirectUrisFromClientConfigurationEndpointMatchRequest extends AbstractCondition {

	public static final String SENT_REDIRECT_URIS_KEY = "registration_client_endpoint_sent_redirect_uris";

	private static final String REQUEST_KEY = "registration_client_endpoint_request_body";
	private static final String RESPONSE_KEY = "registration_client_endpoint_response";

	@Override
	@PreEnvironment(required = RESPONSE_KEY, strings = "redirect_uri")
	public Environment evaluate(Environment env) {
		if (env.containsObject(REQUEST_KEY)) {
			JsonArray sentInRequest = getJsonArrayFromEnvironment(env, REQUEST_KEY, "redirect_uris", "redirect_uris in client configuration request");
			JsonObject sentRedirectUris = new JsonObject();
			sentRedirectUris.add("redirect_uris", sentInRequest.deepCopy());
			env.putObject(SENT_REDIRECT_URIS_KEY, sentRedirectUris);
		}

		Set<String> returned = toStrings(getJsonArrayFromEnvironment(env, RESPONSE_KEY, "body_json.redirect_uris", "redirect_uris in client configuration response"));

		if (!env.containsObject(SENT_REDIRECT_URIS_KEY)) {
			String redirectUri = env.getString("redirect_uri");
			if (!returned.contains(redirectUri)) {
				throw error("redirect_uris in client configuration response does not contain the redirect uri used by this test.",
					args("expected", redirectUri, "actual", returned));
			}
			logSuccess("Client configuration endpoint returned redirect_uris containing the redirect uri used by this test.",
				args("redirect_uri", redirectUri, "redirect_uris", returned));
			return env;
		}

		Set<String> sent = toStrings(getJsonArrayFromEnvironment(env, SENT_REDIRECT_URIS_KEY, "redirect_uris", "redirect_uris sent to the client configuration endpoint"));
		if (!returned.equals(sent)) {
			Set<String> missing = new LinkedHashSet<>(sent);
			missing.removeAll(returned);
			Set<String> unexpected = new LinkedHashSet<>(returned);
			unexpected.removeAll(sent);
			throw error("redirect_uris in client configuration response do not match the redirect_uris sent in the client configuration request.",
				args("expected", sent, "actual", returned, "missing", missing, "unexpected", unexpected));
		}

		logSuccess("Client configuration endpoint returned the same redirect_uris that were sent in the client configuration request.",
			args("redirect_uris", returned));

		return env;
	}

	private Set<String> toStrings(JsonArray redirectUris) {
		Set<String> values = new LinkedHashSet<>();
		for (JsonElement el : redirectUris) {
			if (!el.isJsonPrimitive() || !el.getAsJsonPrimitive().isString()) {
				throw error("Entry in redirect uri array was not a string", args("redirect_uris", redirectUris));
			}
			values.add(OIDFJSON.getString(el));
		}
		return values;
	}
}
