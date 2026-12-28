package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.testmodule.Environment;

import java.math.BigDecimal;

import static net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractTransactionLimitAtAuthorizationFromEnrollmentResponse.TRANSACTION_LIMIT_AT_AUTH_ENV_NAME;

public class EnsureTransactionLimitEqualsAuthorizedValue extends AbstractValidateAmountCondition {

	private static final String ENV_TRANSACTION_LIMIT = "transaction_limit";

	@Override
	public Environment evaluate(Environment env) {
		String transactionLimitAtAuthorization = env.getString(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME);
		if (transactionLimitAtAuthorization == null) {
			throw error("transactionLimit set at authorization is missing, cannot verify it was returned correctly");
		}

		String transactionLimit = env.getString(ENV_TRANSACTION_LIMIT);
		if (transactionLimit == null) {
			throw error("transactionLimit is missing from the AUTHORISED enrollment response",
				args(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME, transactionLimitAtAuthorization));
		}

		BigDecimal transactionLimitValue = parseAmount(transactionLimit, ENV_TRANSACTION_LIMIT);
		BigDecimal transactionLimitAtAuthorizationValue = parseAmount(transactionLimitAtAuthorization, TRANSACTION_LIMIT_AT_AUTH_ENV_NAME);

		if (transactionLimitValue.compareTo(transactionLimitAtAuthorizationValue) != 0) {
			throw error("transactionLimit was not returned unchanged from the value set at authorization",
				args(TRANSACTION_LIMIT_AT_AUTH_ENV_NAME, transactionLimitAtAuthorization,
					ENV_TRANSACTION_LIMIT, transactionLimit));
		}

		logSuccess("transactionLimit matches the value set at authorization", args(ENV_TRANSACTION_LIMIT, transactionLimit));
		return env;
	}
}
