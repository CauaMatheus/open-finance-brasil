package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.testmodule.Environment;

import java.time.Clock;

public class RecordRequestUriExpiryTime extends AbstractCondition {

	public static final String PAR_RESPONSE_TIME_KEY = "par_response_time_millis";
	public static final String REQUEST_URI_EXPIRY_KEY = "request_uri_expiry_time_millis";

	private final Clock clock;

	public RecordRequestUriExpiryTime() {
		this(Clock.systemUTC());
	}

	public RecordRequestUriExpiryTime(Clock clock) {
		this.clock = clock;
	}

	@Override
	@PreEnvironment(required = CallPAREndpoint.RESPONSE_KEY)
	public Environment evaluate(Environment env) {

		Long expiresIn = env.getLong(CallPAREndpoint.RESPONSE_KEY, "body_json.expires_in");
		if (expiresIn == null) {
			throw error("expires_in is missing or empty in the pushed authorization response");
		}

		long now = clock.millis();
		long expiry = now + (expiresIn * 1000L);

		env.putLong(PAR_RESPONSE_TIME_KEY, now);
		env.putLong(REQUEST_URI_EXPIRY_KEY, expiry);

		logSuccess("Recorded the request_uri expiry time based on the pushed authorization response",
			args("par_response_time_millis", now, "expires_in", expiresIn, "request_uri_expiry_time_millis", expiry));

		return env;
	}

}
