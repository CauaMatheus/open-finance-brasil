package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureConcurrentAuthorizationRequestsDidNotConsumeRequestUri extends AbstractCondition {

	private static final String REJECTED_THE_REQUEST_URI =
		"One of the concurrent requests was rejected with invalid_request_uri. Reaching the authorization endpoint must not consume the request_uri, and two requests arriving together must not invalidate it.";
	private static final String SERVER_ERROR =
		"One of the concurrent requests returned a server error, so whether the request_uri survived the pair could not be observed.";
	private static final String REFUSED_FOR_AN_UNRELATED_REASON =
		"One of the concurrent requests was refused for a reason unrelated to the request_uri, so whether the request_uri survived the pair could not be observed.";
	private static final String REFUSED_THE_REQUEST =
		"One of the concurrent requests was refused outright rather than moving the user towards authentication, so whether the request_uri survived the pair could not be observed.";

	@Override
	@PreEnvironment(required = CallAuthorizationEndpointConcurrentlyWithRequestUri.RESPONSES_KEY)
	public Environment evaluate(Environment env) {

		JsonObject wrapper = env.getObject(CallAuthorizationEndpointConcurrentlyWithRequestUri.RESPONSES_KEY);

		int index = 0;
		for (JsonElement element : wrapper.getAsJsonArray("responses")) {
			index++;
			JsonObject response = element.getAsJsonObject();

			if (!response.has(CallAuthorizationEndpointWithRequestUri.ERROR_FIELD)) {
				int status = response.has("status") ? OIDFJSON.getInt(response.get("status")) : 0;
				if (status >= EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri.LOWEST_SERVER_ERROR_STATUS) {
					throw error(SERVER_ERROR, args("request", index, "response", response));
				}
				if (status >= EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri.LOWEST_ERROR_STATUS) {
					throw error(REFUSED_THE_REQUEST, args("request", index, "response", response));
				}
				continue;
			}
			String error = OIDFJSON.getString(response.get(CallAuthorizationEndpointWithRequestUri.ERROR_FIELD));
			if (EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri.INVALID_REQUEST_URI.equals(error)) {
				throw error(REJECTED_THE_REQUEST_URI, args("request", index, "error", error, "response", response));
			}

			throw error(REFUSED_FOR_AN_UNRELATED_REASON, args("request", index, "error", error, "response", response));
		}

		logSuccess("Neither of the concurrent requests rejected the request_uri as invalid", wrapper);

		return env;
	}
}
