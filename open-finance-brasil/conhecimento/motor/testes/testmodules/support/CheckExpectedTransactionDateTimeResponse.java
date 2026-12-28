package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CheckExpectedTransactionDateTimeResponse extends AbstractCheckExpectedDateResponse {

	@Override
	@PreEnvironment(
		required = {"resource_endpoint_response_full", "full_range_response"},
		strings = {"fromTransactionDate", "toTransactionDate"}
	)
	public Environment evaluate(Environment env) {
		return super.evaluate(env); }

	@Override
	protected String getToDateName() { return "toTransactionDate"; }

	@Override
	protected String getFromDateName() { return "fromTransactionDate"; }

	@Override
	protected String getDateField() {
		return "transactionDateTime";
	}
}
