package net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI;

import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.VerifyResourcePollingSequenceStopCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.ResourcesApiPollingTimeout;
import net.openid.conformance.testmodule.Environment;

public class ResourcesApiPollingTimeoutUnlessPollingStopped extends ResourcesApiPollingTimeout {

	@Override
	public Environment evaluate(Environment env) {
		if (VerifyResourcePollingSequenceStopCondition.pollingStopped(env)) {
			log("The last poll did not get a 202, so no timeout is reported");
			return env;
		}
		return super.evaluate(env);
	}
}
