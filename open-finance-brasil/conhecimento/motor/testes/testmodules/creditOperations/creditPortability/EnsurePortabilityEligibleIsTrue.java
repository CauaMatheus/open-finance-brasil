package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsurePortabilityEligibleIsTrue extends AbstractCondition {
	public static final String PORTABILITY_ELIGIBILITY_CHECK_ENV_KEY = "portability_eligibility_check";

	@Override
	public Environment evaluate(Environment env) {
		Boolean portabilityEligibilityCheck = env.getBoolean(PORTABILITY_ELIGIBILITY_CHECK_ENV_KEY);

		if (portabilityEligibilityCheck == null) {
			throw error("portability_eligibility_check environment variable is missing or not a boolean",
				args("portability_eligibility_check", portabilityEligibilityCheck));
		}

		if (!portabilityEligibilityCheck) {
			throw error("portability_eligibility_check is not true",
				args("portability_eligibility_check", portabilityEligibilityCheck, "expected", "true"));
		}

		logSuccess("portability_eligibility_check is true",
			args("portability_eligibility_check", portabilityEligibilityCheck));

		return env;
	}
}

