package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri extends AbstractCondition {

	public static final String INVALID_REQUEST_URI = "invalid_request_uri";

	private static final String REJECTED_THE_REQUEST_URI =
		"The authorization endpoint rejected the request_uri as invalid, but it should still have been usable at this point.";
	private static final String REFUSED_FOR_AN_UNRELATED_REASON =
		"The authorization endpoint refused the request for a reason unrelated to the request_uri, so whether the request_uri was still usable could not be observed.";
	private static final String SERVER_ERROR =
		"The authorization endpoint returned a server error, so whether the request_uri was still usable could not be observed.";
	private static final String REFUSED_THE_REQUEST =
		"The authorization endpoint refused the request outright rather than moving the user towards authentication, so the request_uri was not accepted.";

	public static final int LOWEST_ERROR_STATUS = 400;
	public static final int LOWEST_SERVER_ERROR_STATUS = 500;

	@Override
	@PreEnvironment(required = {
		CallAuthorizationEndpointWithRequestUri.AUTHORIZATION_RESPONSE_KEY,
		CallAuthorizationEndpointWithRequestUri.RESPONSE_KEY
	})
	public Environment evaluate(Environment env) {

		JsonObject response = env.getObject(CallAuthorizationEndpointWithRequestUri.AUTHORIZATION_RESPONSE_KEY);

		if (response.has(CallAuthorizationEndpointWithRequestUri.ERROR_FIELD)) {
			String error = OIDFJSON.getString(response.get(CallAuthorizationEndpointWithRequestUri.ERROR_FIELD));
			if (INVALID_REQUEST_URI.equals(error)) {
				throw error(REJECTED_THE_REQUEST_URI, args("error", error, "response", response));
			}
			throw error(REFUSED_FOR_AN_UNRELATED_REASON, args("error", error, "response", response));
		}

		Integer httpStatus = env.getInteger(CallAuthorizationEndpointWithRequestUri.RESPONSE_KEY, "status");
		if (httpStatus != null && httpStatus >= LOWEST_SERVER_ERROR_STATUS) {
			throw error(SERVER_ERROR, args("http_status", httpStatus, "response", response));
		}
		if (httpStatus != null && httpStatus >= LOWEST_ERROR_STATUS) {
			throw error(REFUSED_THE_REQUEST, args("http_status", httpStatus, "response", response));
		}

		logSuccess("The authorization endpoint accepted the request_uri",
			args("http_status", httpStatus, "authorization_endpoint_response", response));

		return env;
	}
}
