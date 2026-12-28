package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

import java.time.Clock;

public class ComputeSecondsUntilLastHalfOfRequestUriValidity extends AbstractCondition {

	public static final String SECONDS_KEY = "seconds_until_last_half_of_request_uri_validity";

	private final Clock clock;

	public ComputeSecondsUntilLastHalfOfRequestUriValidity() {
		this(Clock.systemUTC());
	}

	public ComputeSecondsUntilLastHalfOfRequestUriValidity(Clock clock) {
		this.clock = clock;
	}

	@Override
	public Environment evaluate(Environment env) {

		Long parResponseTime = env.getLong(RecordRequestUriExpiryTime.PAR_RESPONSE_TIME_KEY);
		if (parResponseTime == null) {
			throw error("The pushed authorization response time was not recorded");
		}

		Long expiry = env.getLong(RecordRequestUriExpiryTime.REQUEST_URI_EXPIRY_KEY);
		if (expiry == null) {
			throw error("The request_uri expiry time was not recorded");
		}

		long midpoint = parResponseTime + (expiry - parResponseTime) / 2;
		long now = clock.millis();
		long seconds = Math.max(0, (midpoint - now + 999) / 1000);

		env.putLong(SECONDS_KEY, seconds);

		logSuccess("Computed the wait until the request_uri enters the last half of its declared validity",
			args("now_millis", now, "validity_midpoint_millis", midpoint, SECONDS_KEY, seconds));

		return env;
	}

}
