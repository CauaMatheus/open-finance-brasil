package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CheckStateInAuthorizationResponse;
import net.openid.conformance.testmodule.Environment;

public class ValidateStateInAuthorizationResponse extends CheckStateInAuthorizationResponse {

	@Override
	@PreEnvironment(required = "authorization_endpoint_response")
	public Environment evaluate(Environment env) {
		String actual = env.getString("authorization_endpoint_response", "state");
		if (Strings.isNullOrEmpty(actual)) {
			JsonObject albAuthentication = env.getObject("alb_authentication");
			throw error(EmptyAuthorizationFragmentError.messageFor(albAuthentication),
				args("alb_authentication_recorded", albAuthentication != null));
		}
		return super.evaluate(env);
	}
}
