package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse;

public class TryExtractTransactionLimitFromEnrollmentResponse extends AbstractTryExtractFromEnrollmentResponse {

	@Override
	protected String fieldName() {
		return "transactionLimit";
	}

	@Override
	protected String envVarName() {
		return "transaction_limit";
	}
}