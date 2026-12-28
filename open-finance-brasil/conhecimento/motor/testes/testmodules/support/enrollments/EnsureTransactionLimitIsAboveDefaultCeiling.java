package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.testmodule.Environment;

import java.math.BigDecimal;

import static net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractTransactionLimitAtAuthorizationFromEnrollmentResponse.TRANSACTION_LIMIT_AT_AUTH_ENV_NAME;

public class EnsureTransactionLimitIsAboveDefaultCeiling extends AbstractValidateAmountCondition {

	private static final BigDecimal DEFAULT_CEILING = new BigDecimal("500");

	@Override
	public Environment evaluate(Environment env) {
		String transactionLimit = env.getString(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME);

		if (transactionLimit == null) {
			throw error("transactionLimit is missing, but a custom limit above 500 BRL was expected");
		}

		BigDecimal transactionLimitValue = parseAmount(transactionLimit, TRANSACTION_LIMIT_AT_AUTH_ENV_NAME);

		if (transactionLimitValue.compareTo(DEFAULT_CEILING) <= 0) {
			throw error("transactionLimit is not above the default 500 BRL ceiling",
				args(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME, transactionLimit));
		}

		logSuccess("transactionLimit is above the default 500 BRL ceiling",
			args(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME, transactionLimit));
		return env;
	}
}
