package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SaveConsentResponse extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String SAVED_ENV_KEY = "saved_" + RESPONSE_ENV_KEY;

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	@PostEnvironment(required = SAVED_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject response = env.getObject(RESPONSE_ENV_KEY);
		env.putObject(SAVED_ENV_KEY, response.deepCopy());
		logSuccess("Recurring consent response has been saved to the environment");
		return env;
	}
}
