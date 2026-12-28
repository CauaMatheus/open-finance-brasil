package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

public class VerifyResourcePollingSequenceStopCondition extends AbstractCondition {

	public static final String STOP_POLLING_ENV_KEY = "200Ok_or_differentCode_found";

	public static boolean pollingStopped(Environment env) {
		return Boolean.TRUE.equals(env.getBoolean(STOP_POLLING_ENV_KEY));
	}

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		int status = env.getInteger("resource_endpoint_response_full", "status");

		env.putBoolean(STOP_POLLING_ENV_KEY, false);
		if(status != HttpStatus.ACCEPTED.value()) {
			env.putBoolean(STOP_POLLING_ENV_KEY, true);
			log("A status code different from 202 was found, stop polling.");
		} else {
			log("A status code different from 200 was found, keep polling");
		}

		return env;
	}
}
