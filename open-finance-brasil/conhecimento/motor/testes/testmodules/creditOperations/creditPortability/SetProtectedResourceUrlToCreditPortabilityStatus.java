package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToCreditPortabilityStatus extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {
		setApi("credit-portability");
		String portabilityId = env.getString("portability_id");
		setEndpoint("/portabilities/" + portabilityId);

		return super.evaluate(env);
	}
}
