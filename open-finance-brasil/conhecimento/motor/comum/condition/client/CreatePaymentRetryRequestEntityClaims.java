package net.openid.conformance.condition.client;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CreatePaymentRetryRequestEntityClaims extends AbstractCondition {

	@Override
	@PreEnvironment(required = "brazilPixPaymentRetryBody" )
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		JsonObject brazilPixPaymentRetryBody = env.getObject("brazilPixPaymentRetryBody");
		env.putObject("resource_request_entity_claims", brazilPixPaymentRetryBody);

		logSuccess(args("resource_request_entity_claims", brazilPixPaymentRetryBody));
		return env;
	}

}
