package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class AddDummyDebtorAndPaymentValueToConfig extends AbstractCondition {
	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {

		String dummyString = "dummyDataFilledByEnrollmentsResponse";
		env.putString("config", "resource.debtorAccountIspb", dummyString);
		env.putString("config", "resource.debtorAccountIssuer", dummyString);
		env.putString("config", "resource.debtorAccountNumber", dummyString);
		env.putString("config", "resource.debtorAccountType", dummyString);
		env.putString("config", "resource.paymentAmount", dummyString);

		logSuccess("Dummy Debtor and Payment Value added successfully. Actual values will be extracted from GET Enrollments server response", args("value", dummyString));
		return env;
	}
}
