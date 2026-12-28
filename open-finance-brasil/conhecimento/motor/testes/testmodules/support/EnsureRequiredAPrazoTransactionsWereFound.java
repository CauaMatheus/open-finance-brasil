package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsureRequiredAPrazoTransactionsWereFound extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		throw error("No transaction with paymentType = A_PRAZO matching this test's requirements was found in the response. " +
			"This test requires an account containing A_PRAZO transactions (see Payload Restriction in the test summary).");
	}
}