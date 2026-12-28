package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SetCountIterationToZero extends AbstractCondition {
	public static final String COUNT_ITERATION_ENV_KEY = "count_iteration";

	@Override
	@PostEnvironment(strings = COUNT_ITERATION_ENV_KEY)
	public Environment evaluate(Environment env) {
		env.putString(COUNT_ITERATION_ENV_KEY, "0");

		logSuccess("countIteration set successfully",
			args("count_iteration", env.getString(COUNT_ITERATION_ENV_KEY)));

		return env;
	}
}

