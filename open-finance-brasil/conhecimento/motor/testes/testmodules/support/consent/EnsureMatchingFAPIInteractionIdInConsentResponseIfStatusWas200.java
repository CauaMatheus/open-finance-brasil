package net.openid.conformance.openbanking_brasil.testmodules.support.consent;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

import java.util.Optional;

public class EnsureMatchingFAPIInteractionIdInConsentResponseIfStatusWas200 extends EnsureMatchingFAPIInteractionId {

	@Override
	@PreEnvironment(required = {"consent_endpoint_response_full", "resource_endpoint_response_headers"}, strings = "fapi_interaction_id")
	public Environment evaluate(Environment env) {
		Integer status = Optional.ofNullable(env.getInteger("consent_endpoint_response_full", "status"))
			.orElseGet(() -> env.getInteger("consent_endpoint_response_full", "code"));
		if (status == null || status != HttpStatus.OK.value()) {
			log("The consent endpoint answered " + status + ", a response that does not declare the x-fapi-interaction-id header, so the echo is not checked", args("status", String.valueOf(status)));
			return env;
		}
		return super.evaluate(env);
	}
}
