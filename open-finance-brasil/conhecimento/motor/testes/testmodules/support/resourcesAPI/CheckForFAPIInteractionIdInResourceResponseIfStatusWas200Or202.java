package net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

public class CheckForFAPIInteractionIdInResourceResponseIfStatusWas200Or202 extends CheckForFAPIInteractionIdInResourceResponse {

	@Override
	@PreEnvironment(required = {"resource_endpoint_response_full", "resource_endpoint_response_headers"})
	public Environment evaluate(Environment env) {
		int status = env.getInteger("resource_endpoint_response_full", "status");
		if (status != HttpStatus.OK.value() && status != HttpStatus.ACCEPTED.value()) {
			log("The Resources API answered " + status + ", a response that does not declare the x-fapi-interaction-id header, so its presence is not checked", args("status", status));
			return env;
		}
		return super.evaluate(env);
	}
}
