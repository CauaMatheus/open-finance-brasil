package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CalculateAmountOfPaymentsToExceedDailyLimit extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {"transaction_limit", "daily_limit"})
	public Environment evaluate(Environment env) {
		double transactionLimit = Double.parseDouble(env.getString("transaction_limit"));
		double dailyLimit = Double.parseDouble(env.getString("daily_limit"));

		if (transactionLimit <= 0) {
			throw error("The transactionLimit extracted from the GET enrollments response must be greater than 0");
		}

		int amountOfPayments = (int) (dailyLimit / transactionLimit) + 1;
		if (amountOfPayments < 1) {
			throw error("Could not derive a valid number of payment flows from the enrollment limits");
		}

		env.putInteger("amount_of_payments", amountOfPayments);
		logSuccess("Calculated the number of payment flows needed to exceed the daily limit");
		return env;
	}
}
