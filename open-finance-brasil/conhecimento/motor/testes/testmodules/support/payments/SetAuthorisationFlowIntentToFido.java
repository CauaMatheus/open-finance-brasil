package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SetAuthorisationFlowIntentToFido extends AbstractCondition {

	@Override
	@PostEnvironment(strings = "authorisation_flow_intent")
	public Environment evaluate(Environment env) {
		env.putString("authorisation_flow_intent", "FIDO_FLOW");
		logSuccess("Set authorisation flow intent to FIDO_FLOW");
		return env;
	}
}
