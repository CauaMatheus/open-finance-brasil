package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToPayrollCreditPortabilityPaymentEndpoint extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {
		String portabilityId = env.getString("portability_id");
		setApi("payroll-credit-portability");
		setEndpoint(String.format("/portabilities/%s/payment", portabilityId));

		return super.evaluate(env);
	}
}
