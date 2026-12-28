package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.testmodule.Environment;

public class CheckPARResponseExpiresInIsAtLeast120Seconds extends AbstractCheckPARResponseExpiresIn {

	public static final long MINIMUM_EXPIRES_IN_SECONDS = 120;

	@Override
	@PreEnvironment(required = CallPAREndpoint.RESPONSE_KEY)
	public Environment evaluate(Environment env) {

		long expiresIn = getDeclaredExpiresIn(env);

		if (expiresIn < MINIMUM_EXPIRES_IN_SECONDS) {
			throw error("The declared request_uri lifetime must have a minimum validity of 120 seconds, " +
					"but the pushed authorization response declared a shorter lifetime",
				args("expires_in", expiresIn, "minimum", MINIMUM_EXPIRES_IN_SECONDS));
		}

		logSuccess("expires_in is at least the 120 seconds required by FAPI-BR v2.2.1",
			args("expires_in", expiresIn));

		return env;
	}
}
