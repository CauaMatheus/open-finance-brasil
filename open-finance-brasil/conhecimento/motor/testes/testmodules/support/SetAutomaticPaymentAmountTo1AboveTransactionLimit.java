package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount;

import net.openid.conformance.testmodule.Environment;

public class SetAutomaticPaymentAmountTo1AboveTransactionLimit extends AbstractSetAutomaticPaymentAmount {

	String transactionLimit;
	@Override
	public Environment evaluate(Environment env) {
		transactionLimit = env.getString("transaction_limit");
		return super.evaluate(env);
	}
	@Override
	protected String automaticPaymentAmount() {
		double value = Double.parseDouble(transactionLimit) + 1;
		return String.format("%.2f", value);	}
}
