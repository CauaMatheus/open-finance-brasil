package net.openid.conformance.openbanking_brasil.testmodules.support.consent;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class AddLoggedUserNameToConsentRequest extends AbstractCondition {

	public static final String LOGGED_USER_NAME_CONFIG_PATH = "consent.loggedUserName";

	public static final String DEFAULT_LOGGED_USER_NAME = "Joaquim Silva";

	@Override
	@PreEnvironment(required = {"config", "consent_endpoint_request"})
	@PostEnvironment(required = "consent_endpoint_request")
	public Environment evaluate(Environment env) {
		String configuredName = env.getString("config", LOGGED_USER_NAME_CONFIG_PATH);
		boolean usingDefault = Strings.isNullOrEmpty(configuredName);
		String loggedUserName = usingDefault ? DEFAULT_LOGGED_USER_NAME : configuredName;

		JsonObject consentRequest = env.getObject("consent_endpoint_request");

		JsonObject data = consentRequest.getAsJsonObject("data");
		JsonObject loggedUser = data == null ? null : data.getAsJsonObject("loggedUser");

		if (loggedUser == null) {
			throw error("The consent request has no data.loggedUser to add the name to - a CPF must be set in the test configuration",
				args("config_field", LOGGED_USER_NAME_CONFIG_PATH, "consent_endpoint_request", consentRequest));
		}

		loggedUser.addProperty("name", loggedUserName);

		if (usingDefault) {
			logSuccess("No logged user name was provided in the test configuration, so the default was used for the optional loggedUser.name",
				args("name", loggedUserName,
					"source", "default",
					"config_field", LOGGED_USER_NAME_CONFIG_PATH,
					"consent_endpoint_request", consentRequest));
		} else {
			logSuccess("Added the configured logged user name as the optional loggedUser.name",
				args("name", loggedUserName,
					"source", "test configuration",
					"config_field", LOGGED_USER_NAME_CONFIG_PATH,
					"consent_endpoint_request", consentRequest));
		}

		return env;
	}
}
