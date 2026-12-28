package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

/**
 * Hardcodes {@code resource.paymentAmount} to 1.00 for the alphanumeric CNPJ payments test plan. The payment amount
 * is not something the participant needs to choose for these tests (they do not validate transaction limits/values):
 * the expected payment statuses come from the flow (e.g. SCHD from the future schedule date), not from the amount.
 * So the field is not exposed in the config form and the value is fixed here.
 */
public class SetResourcePaymentAmountToOneReal extends AbstractCondition {

	private static final String FIXED_AMOUNT = "1.00";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		env.putString("config", "resource.paymentAmount", FIXED_AMOUNT);
		logSuccess("Hardcoded resource.paymentAmount", args("paymentAmount", FIXED_AMOUNT));
		return env;
	}
}
