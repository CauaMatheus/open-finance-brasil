package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToPayrollCreditPortabilityStatus extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {
		setApi("payroll-credit-portability");
		String portabilityId = env.getString("portability_id");
		setEndpoint("/portabilities/" + portabilityId);

		return super.evaluate(env);
	}
}
