package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureRequestUriWasNotRejectedWithinItsDeclaredValidity extends AbstractCondition {

	public static final String INVALID_REQUEST_URI_ERROR = "invalid_request_uri";

	public static boolean requestUriWasRejected(Environment env) {
		return INVALID_REQUEST_URI_ERROR.equals(
			env.getString(ExtractAuthorizationEndpointResponseFromCallback.RESPONSE_KEY, "error"));
	}

	public static boolean requestUriWasRejectedWithinDeclaredValidity(Environment env) {
		return requestUriWasRejected(env) && CheckCallbackReceivedBeforeRequestUriExpiry.callbackReceivedBeforeExpiry(env);
	}

	@Override
	@PreEnvironment(required = ExtractAuthorizationEndpointResponseFromCallback.RESPONSE_KEY, strings = CheckCallbackReceivedBeforeRequestUriExpiry.RESULT_KEY)
	public Environment evaluate(Environment env) {

		String error = env.getString(ExtractAuthorizationEndpointResponseFromCallback.RESPONSE_KEY, "error");
		String timing = env.getString(CheckCallbackReceivedBeforeRequestUriExpiry.RESULT_KEY);

		if (!requestUriWasRejected(env)) {
			logSuccess("The callback did not carry an invalid_request_uri error, so the request_uri was not rejected",
				args("error", Strings.nullToEmpty(error)));
			return env;
		}

		if (requestUriWasRejectedWithinDeclaredValidity(env)) {
			throw error("The institution rejected the request_uri while it was still within the validity declared on the pushed authorization response",
				args("error", error, CheckCallbackReceivedBeforeRequestUriExpiry.RESULT_KEY, timing));
		}

		logSuccess("The invalid_request_uri error reached the client only after the declared expiry, so it cannot be attributed to a rejection within the validity",
			args("error", error, CheckCallbackReceivedBeforeRequestUriExpiry.RESULT_KEY, timing));

		return env;
	}

}
