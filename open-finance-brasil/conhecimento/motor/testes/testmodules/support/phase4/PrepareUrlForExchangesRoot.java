package net.openid.conformance.openbanking_brasil.testmodules.support.phase4;

import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class PrepareUrlForExchangesRoot extends ResourceBuilder {

	@Override
	public Environment evaluate(Environment env) {

		setApi("exchanges");
		setEndpoint("/operations");

		return super.evaluate(env);
	}
}