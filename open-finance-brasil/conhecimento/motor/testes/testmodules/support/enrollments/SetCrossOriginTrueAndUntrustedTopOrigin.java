package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class SetCrossOriginTrueAndUntrustedTopOrigin extends AbstractCondition {

	private static final String UNTRUSTED_TOP_ORIGIN =
		"https://untrusted-top-origin.conformance-suite.example.com";

	@Override
	public Environment evaluate(Environment env) {
		env.putBoolean("cross_origin", true);
		env.putString("top_origin", UNTRUSTED_TOP_ORIGIN);

		logSuccess("Cross Origin enabled with a fixed, unregistered Top Origin",
			args("top_origin", UNTRUSTED_TOP_ORIGIN));

		return env;
	}
}
