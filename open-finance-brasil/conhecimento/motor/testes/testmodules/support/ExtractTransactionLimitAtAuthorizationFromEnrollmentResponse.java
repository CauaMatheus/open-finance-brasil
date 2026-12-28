package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse;

public class ExtractTransactionLimitAtAuthorizationFromEnrollmentResponse extends AbstractExtractFromEnrollmentResponse {

	public static final String TRANSACTION_LIMIT_AT_AUTH_ENV_NAME = "transaction_limit_at_authorization";

	@Override
	protected String fieldName() {
		return "transactionLimit";
	}

	@Override
	protected String envVarName() {
		return TRANSACTION_LIMIT_AT_AUTH_ENV_NAME;
	}
}
