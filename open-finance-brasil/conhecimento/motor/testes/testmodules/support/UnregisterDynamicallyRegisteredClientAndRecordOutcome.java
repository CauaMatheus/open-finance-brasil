package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.testmodule.Environment;

public class UnregisterDynamicallyRegisteredClientAndRecordOutcome extends UnregisterDynamicallyRegisteredClient {

	public static final String CLIENT_UNREGISTERED = "client_unregistered";

	@Override
	@PreEnvironment(required = "client")
	public Environment evaluate(Environment env) {
		env.removeNativeValue(CLIENT_UNREGISTERED);
		Environment result = super.evaluate(env);
		env.putBoolean(CLIENT_UNREGISTERED, true);
		return result;
	}
}
