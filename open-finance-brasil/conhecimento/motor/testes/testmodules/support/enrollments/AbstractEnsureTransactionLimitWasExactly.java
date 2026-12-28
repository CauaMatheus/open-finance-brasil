package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.testmodule.Environment;

import java.math.BigDecimal;

public abstract class AbstractEnsureTransactionLimitWasExactly extends AbstractValidateAmountCondition {

	private static final String ENV_TRANSACTION_LIMIT = "transaction_limit";

	protected abstract String getExpectedTransactionLimit();

	@Override
	public Environment evaluate(Environment env) {
		String expectedTransactionLimit = getExpectedTransactionLimit();
		String transactionLimit = env.getString(ENV_TRANSACTION_LIMIT);
		if (transactionLimit == null) {
			throw error("transactionLimit is missing, but a value of exactly " + expectedTransactionLimit + " BRL was expected");
		}

		BigDecimal transactionLimitValue = parseAmount(transactionLimit, ENV_TRANSACTION_LIMIT);
		BigDecimal expectedValue = parseAmount(expectedTransactionLimit, "expected transactionLimit");

		if (transactionLimitValue.compareTo(expectedValue) != 0) {
			throw error("transactionLimit is not exactly " + expectedTransactionLimit + " BRL",
				args(ENV_TRANSACTION_LIMIT, transactionLimit, "expected", expectedTransactionLimit));
		}

		logSuccess("transactionLimit is exactly " + expectedTransactionLimit + " BRL", args(ENV_TRANSACTION_LIMIT, transactionLimit));
		return env;
	}
}
