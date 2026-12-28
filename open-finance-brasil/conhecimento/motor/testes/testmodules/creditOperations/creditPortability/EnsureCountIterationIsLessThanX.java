package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public abstract class EnsureCountIterationIsLessThanX extends AbstractCondition {
	public static final String COUNT_ITERATION_ENV_KEY = "count_iteration";

	@Override
	@PreEnvironment(strings = COUNT_ITERATION_ENV_KEY)
	public Environment evaluate(Environment env) {
		String countIterationStr = env.getString(COUNT_ITERATION_ENV_KEY);
		Integer countIteration = null;

		try {
			countIteration = Integer.parseInt(countIterationStr);
		} catch (NumberFormatException e) {
			throw error("countIteration environment variable is not a valid integer",
				args("count_iteration", countIterationStr));
		}

		int maxValue = getMaxValue();
		if (countIteration >= maxValue) {
			throw error("countIteration is not less than " + maxValue,
				args("count_iteration", countIteration, "expected", "less than " + maxValue));
		}

		logSuccess("countIteration is less than " + maxValue,
			args("count_iteration", countIteration));

		return env;
	}

	protected abstract int getMaxValue();
}
