package net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

public class EnsureMatchingFAPIInteractionIdIfStatusWas200Or202 extends EnsureMatchingFAPIInteractionId {

	@Override
	@PreEnvironment(required = {"resource_endpoint_response_full", "resource_endpoint_response_headers"}, strings = "fapi_interaction_id")
	public Environment evaluate(Environment env) {
		int status = env.getInteger("resource_endpoint_response_full", "status");
		if (status != HttpStatus.OK.value() && status != HttpStatus.ACCEPTED.value()) {
			log("The Resources API answered " + status + ", a response that does not declare the x-fapi-interaction-id header, so the echo is not checked", args("status", status));
			return env;
		}
		return super.evaluate(env);
	}
}
