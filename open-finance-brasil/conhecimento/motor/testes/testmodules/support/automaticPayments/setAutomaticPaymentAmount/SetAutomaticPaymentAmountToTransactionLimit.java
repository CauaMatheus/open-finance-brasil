package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount;

import net.openid.conformance.testmodule.Environment;

public class SetAutomaticPaymentAmountToTransactionLimit extends AbstractSetAutomaticPaymentAmount {

	String transactionLimit;

	@Override
	public Environment evaluate(Environment env) {
		transactionLimit = env.getString("transaction_limit");
		return super.evaluate(env);
	}
	@Override
	protected String automaticPaymentAmount() {
		return transactionLimit;
	}
}
