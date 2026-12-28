package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToPayrollCreditPortabilityAccountData extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {
		setApi("payroll-credit-portability");
		setEndpoint("/portabilities/" + env.getString("portability_id") + "/account-data");

		return super.evaluate(env);
	}
}
