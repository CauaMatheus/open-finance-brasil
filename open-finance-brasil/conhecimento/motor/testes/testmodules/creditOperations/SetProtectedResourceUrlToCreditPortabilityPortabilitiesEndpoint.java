package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {

		setApi("credit-portability");
		setEndpoint("/portabilities");
		setVersion(1);

		return super.evaluate(env);
	}
}

