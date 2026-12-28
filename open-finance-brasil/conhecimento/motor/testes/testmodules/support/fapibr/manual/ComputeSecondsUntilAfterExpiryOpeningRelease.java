package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

import java.time.Clock;

public class ComputeSecondsUntilAfterExpiryOpeningRelease extends AbstractCondition {

	public static final String BEFORE_EXPIRY_OPENING_TIME_KEY = "before_expiry_opening_click_time_millis";
	public static final String SECONDS_KEY = "seconds_until_after_expiry_opening_release";
	public static final long MINIMUM_SECONDS_AFTER_OPENING = 60;

	private final Clock clock;

	public ComputeSecondsUntilAfterExpiryOpeningRelease() {
		this(Clock.systemUTC());
	}

	public ComputeSecondsUntilAfterExpiryOpeningRelease(Clock clock) {
		this.clock = clock;
	}

	@Override
	public Environment evaluate(Environment env) {

		Long expiry = env.getLong(RecordRequestUriExpiryTime.REQUEST_URI_EXPIRY_KEY);
		if (expiry == null) {
			throw error("The request_uri expiry time was not recorded");
		}

		Long openingTime = env.getLong(BEFORE_EXPIRY_OPENING_TIME_KEY);
		if (openingTime == null) {
			throw error("The before-expiry opening time was not recorded");
		}

		long release = Math.max(expiry, openingTime + MINIMUM_SECONDS_AFTER_OPENING * 1000L);
		long now = clock.millis();
		long seconds = Math.max(0, (release - now + 999) / 1000);

		env.putLong(SECONDS_KEY, seconds);

		logSuccess("Computed the wait until the after-expiry opening can be released, as the later of the request_uri expiry and sixty seconds after the before-expiry opening",
			args("request_uri_expiry_time_millis", expiry, BEFORE_EXPIRY_OPENING_TIME_KEY, openingTime,
				"release_time_millis", release, SECONDS_KEY, seconds));

		return env;
	}

}
