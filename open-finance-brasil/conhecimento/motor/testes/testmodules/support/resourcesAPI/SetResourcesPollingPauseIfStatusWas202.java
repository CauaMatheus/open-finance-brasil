package net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

public class SetResourcesPollingPauseIfStatusWas202 extends AbstractCondition {

	public static final String POST_SEQUENCE_PAUSE_ENV_KEY = "postSequencePauseTime";

	private final int intervalSeconds;

	public SetResourcesPollingPauseIfStatusWas202(int intervalSeconds) {
		this.intervalSeconds = intervalSeconds;
	}

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		int status = env.getInteger("resource_endpoint_response_full", "status");
		if (status != HttpStatus.ACCEPTED.value()) {
			env.putInteger(POST_SEQUENCE_PAUSE_ENV_KEY, 0);
			log("The Resources API answered " + status + " instead of 202, so polling ends without waiting", args("status", status));
			return env;
		}
		env.putInteger(POST_SEQUENCE_PAUSE_ENV_KEY, intervalSeconds);
		log("The Resources API answered 202, so polling continues after the interval", args("pause", intervalSeconds));
		return env;
	}
}
