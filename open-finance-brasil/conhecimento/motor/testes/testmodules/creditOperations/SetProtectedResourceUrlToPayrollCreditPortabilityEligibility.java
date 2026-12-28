package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToPayrollCreditPortabilityEligibility extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {
		setApi("payroll-credit-portability");
		setVersion(1);
		setEndpoint("/credit-operations/" + env.getString("contractId") + "/portability-eligibility");
		return super.evaluate(env);
	}
}
