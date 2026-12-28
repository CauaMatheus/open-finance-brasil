package net.openid.conformance.openbanking_brasil.testmodules.support.consent;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

import java.util.Optional;

public class CheckForFAPIInteractionIdInConsentResponseIfStatusWas200 extends CheckForFAPIInteractionIdInResourceResponse {

	@Override
	@PreEnvironment(required = {"consent_endpoint_response_full", "resource_endpoint_response_headers"})
	public Environment evaluate(Environment env) {
		Integer status = Optional.ofNullable(env.getInteger("consent_endpoint_response_full", "status"))
			.orElseGet(() -> env.getInteger("consent_endpoint_response_full", "code"));
		if (status == null || status != HttpStatus.OK.value()) {
			log("The consent endpoint answered " + status + ", a response that does not declare the x-fapi-interaction-id header, so its presence is not checked", args("status", String.valueOf(status)));
			return env;
		}
		return super.evaluate(env);
	}
}
