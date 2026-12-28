package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SetResourcePaymentAmountToCentralBankDefinedDictAmount extends AbstractCondition {

	private static final String FIXED_AMOUNT = "11.11";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		env.putString("config", "resource.paymentAmount", FIXED_AMOUNT);
		logSuccess("Hardcoded resource.paymentAmount", args("paymentAmount", FIXED_AMOUNT));
		return env;
	}
}
