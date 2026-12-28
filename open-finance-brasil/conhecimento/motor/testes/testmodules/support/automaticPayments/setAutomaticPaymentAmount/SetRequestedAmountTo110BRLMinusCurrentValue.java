package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SetRequestedAmountTo110BRLMinusCurrentValue extends AbstractCondition {

	@Override
	@PreEnvironment(strings = "firstAmount")
	public Environment evaluate(Environment env) {
		String firstAmountStr = env.getString("firstAmount");
		int firstAmount = Integer.parseInt(firstAmountStr);
		int amount = 110 - firstAmount;
		String amountValue = String.format("%.2f", amount / 100.0);
		env.putString("requested_amount_2", amountValue);
		logSuccess("Set requested_amount_2 to 1.10 BRL minus first requested amount", args("requested_amount_2", amountValue));
		return env;
	}
}
