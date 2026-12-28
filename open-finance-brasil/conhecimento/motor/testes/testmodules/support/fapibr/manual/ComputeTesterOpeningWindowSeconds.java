package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.testmodule.Environment;

public class ComputeTesterOpeningWindowSeconds extends AbstractCondition {

	public static final String WINDOW_KEY = "tester_opening_window_seconds";
	public static final long MINIMUM_WINDOW_SECONDS = 60;

	@Override
	@PreEnvironment(required = CallPAREndpoint.RESPONSE_KEY)
	public Environment evaluate(Environment env) {

		Long expiresIn = env.getLong(CallPAREndpoint.RESPONSE_KEY, "body_json.expires_in");
		if (expiresIn == null) {
			throw error("expires_in is missing or empty in the pushed authorization response");
		}

		long window = Math.max(expiresIn / 4, MINIMUM_WINDOW_SECONDS);

		env.putLong(WINDOW_KEY, window);

		logSuccess("Computed the window the tester is given at each opening step",
			args("expires_in", expiresIn, "tester_opening_window_seconds", window));

		return env;
	}

}
