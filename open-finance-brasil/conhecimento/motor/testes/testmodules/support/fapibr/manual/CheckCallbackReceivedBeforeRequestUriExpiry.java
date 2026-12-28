package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CheckCallbackReceivedBeforeRequestUriExpiry extends AbstractCondition {

	public static final String CALLBACK_TIME_KEY = "authorization_callback_time_millis";
	public static final String RESULT_KEY = "request_uri_consumption_timing";
	public static final String BEFORE_EXPIRY = "before_expiry";
	public static final String AFTER_EXPIRY = "after_expiry";

	public static boolean callbackReceivedBeforeExpiry(Environment env) {
		return BEFORE_EXPIRY.equals(env.getString(RESULT_KEY));
	}

	@Override
	@PostEnvironment(strings = RESULT_KEY)
	public Environment evaluate(Environment env) {

		Long callbackTime = env.getLong(CALLBACK_TIME_KEY);
		if (callbackTime == null) {
			throw error("The authorization callback arrival time was not recorded");
		}

		Long expiry = env.getLong(RecordRequestUriExpiryTime.REQUEST_URI_EXPIRY_KEY);
		if (expiry == null) {
			throw error("The request_uri expiry time was not recorded");
		}

		String result = callbackTime < expiry ? BEFORE_EXPIRY : AFTER_EXPIRY;

		env.putString(RESULT_KEY, result);

		logSuccess("Compared the authorization callback arrival against the recorded request_uri expiry",
			args(CALLBACK_TIME_KEY, callbackTime, "request_uri_expiry_time_millis", expiry, RESULT_KEY, result));

		return env;
	}

}
