package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.staterouting.StateRoutingCollisionException;
import net.openid.conformance.extensions.yacs.staterouting.StateRoutingRegistry;
import net.openid.conformance.testmodule.Environment;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;

public class RegisterStateForStateRouting extends AbstractCondition {

	@Override
	@PreEnvironment(strings = "state")
	public Environment evaluate(Environment env) {
		String state = env.getString("state");

		StateRoutingRegistry registry;
		try {
			registry = SpringContext.getBean(StateRoutingRegistry.class);
		} catch (NoSuchBeanDefinitionException e) {
			throw error("This test uses the FVP's fixed redirect_uri, but state routing is not available on this server");
		}

		try {
			registry.register(state, getTestId());
		} catch (StateRoutingCollisionException e) {
			throw error("The state created for this authorization request is already in use by another running test, "
				+ "so the authorization response could not be routed back to this test. Please rerun the test.",
				args("state", state));
		}

		logSuccess("Registered the state so the authorization response on the FVP's fixed redirect_uri is routed back to this test",
			args("state", state));
		return env;
	}
}
