package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import static com.google.common.base.Strings.isNullOrEmpty;

public class SetCrossOriginTrueAndTopOriginFromConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {

		String topOrigin =
			getStringFromEnvironment(env, "config", "resource.topOrigin", "Top Origin");

		if (isNullOrEmpty(topOrigin)) {
			throw error("Top Origin is empty");
		}

		env.putBoolean("cross_origin", true);
		env.putString("top_origin", topOrigin);

		logSuccess("Cross Origin enabled with the configured Top Origin", args("top_origin", topOrigin));
		return env;
	}
}
