package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.testmodule.Environment;

public class CheckPARResponseExpiresInIsNotLongerThan600Seconds extends AbstractCheckPARResponseExpiresIn {

	public static final long MAXIMUM_EXPIRES_IN_SECONDS = 600;

	@Override
	@PreEnvironment(required = CallPAREndpoint.RESPONSE_KEY)
	public Environment evaluate(Environment env) {

		long expiresIn = getDeclaredExpiresIn(env);

		if (expiresIn > MAXIMUM_EXPIRES_IN_SECONDS) {
			throw error("For the purpose of this test the declared request_uri lifetime must not exceed 600 seconds.",
				args("expires_in", expiresIn, "maximum", MAXIMUM_EXPIRES_IN_SECONDS));
		}

		logSuccess("The declared request_uri lifetime is within the range this test can observe",
			args("expires_in", expiresIn));

		return env;
	}
}
