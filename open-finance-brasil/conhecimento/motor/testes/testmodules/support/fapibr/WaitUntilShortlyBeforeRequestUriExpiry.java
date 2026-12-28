package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.common.AbstractWaitForSpecifiedSeconds;
import net.openid.conformance.testmodule.Environment;

public class WaitUntilShortlyBeforeRequestUriExpiry extends AbstractWaitForSpecifiedSeconds {

	public static final long MARGIN_SECONDS = 10;

	@Override
	protected long getExpectedWaitSeconds(Environment env) {

		Long expiresIn = env.getLong("expires_in");
		if (expiresIn == null) {
			throw error("Missing key expires_in");
		}

		long wait = expiresIn - MARGIN_SECONDS;
		if (wait <= 0) {
			throw error("The declared request_uri lifetime is too short to check the boundary before it, as the " +
					"margin allowed for clock skew is longer than the whole lifetime",
				args("expires_in", expiresIn, "margin", MARGIN_SECONDS));
		}
		return wait;
	}
}
