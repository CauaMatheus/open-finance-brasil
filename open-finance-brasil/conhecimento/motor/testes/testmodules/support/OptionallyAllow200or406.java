package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;

public class OptionallyAllow200or406 extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {

		int statusCode = env.getInteger("resource_endpoint_response_full", "status");

		if (statusCode == HttpStatus.OK.value()) {
			env.putString("status_ok", "ok");
			env.removeNativeValue("status_not_acceptable");
		} else if (statusCode == HttpStatus.NOT_ACCEPTABLE.value()) {
			env.putString("status_not_acceptable", "not_acceptable");
			env.removeNativeValue("status_ok");
		} else {
			throw error("endpoint returned an unexpected http status - either 200 or 406 accepted", args("http_status", statusCode));
		}

		logSuccess("endpoint returned the expected http status", args("http_status", statusCode));

		return env;
	}
}
