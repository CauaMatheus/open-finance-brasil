package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

import java.util.Random;

public class SetRequestedAmountToRandomValue extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		Random random = new Random();
		int amount = random.nextInt(10, 50);
		String amountStr = String.format("%d", amount);
		String amountValue = String.format("%.2f", amount / 100.0);

		env.putString("firstAmount", amountStr);
		env.putString("requested_amount", amountValue);
		logSuccess("Set requested_amount to a random value", args("requested_amount", amountValue));
		return env;
	}
}
