package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.Clock;

public class CheckCurrentTimeAgainstRequestUriExpiry extends AbstractCondition {

	public static final String RESULT_KEY = "request_uri_lifetime_check";
	public static final String WITHIN = "within";
	public static final String EXPIRED = "expired";

	private final Clock clock;

	public CheckCurrentTimeAgainstRequestUriExpiry() {
		this(Clock.systemUTC());
	}

	public CheckCurrentTimeAgainstRequestUriExpiry(Clock clock) {
		this.clock = clock;
	}

	public static boolean requestUriExpired(Environment env) {
		return EXPIRED.equals(env.getString(RESULT_KEY));
	}

	@Override
	@PostEnvironment(strings = RESULT_KEY)
	public Environment evaluate(Environment env) {

		Long expiry = env.getLong(RecordRequestUriExpiryTime.REQUEST_URI_EXPIRY_KEY);
		if (expiry == null) {
			throw error("The request_uri expiry time was not recorded");
		}

		long now = clock.millis();
		String result = now < expiry ? WITHIN : EXPIRED;

		env.putString(RESULT_KEY, result);

		logSuccess("Checked the current time against the recorded request_uri expiry",
			args("now_millis", now, "request_uri_expiry_time_millis", expiry, RESULT_KEY, result));

		return env;
	}

}
