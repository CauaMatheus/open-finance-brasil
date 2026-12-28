package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsureTransactionLimitIsAbsentFromEnrollmentResponse extends AbstractCondition {

	private static final String ENV_TRANSACTION_LIMIT = "transaction_limit";

	@Override
	public Environment evaluate(Environment env) {
		String transactionLimit = env.getString(ENV_TRANSACTION_LIMIT);

		if (transactionLimit != null) {
			throw error("data.transactionLimit is present in the enrollments response, but no custom limit was set",
				args(ENV_TRANSACTION_LIMIT, transactionLimit));
		}

		logSuccess("data.transactionLimit is correctly absent from the enrollments response");
		return env;
	}
}
