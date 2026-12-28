package net.openid.conformance.openbanking_brasil.testmodules.support.consent;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import static net.openid.conformance.openbanking_brasil.testmodules.support.consent.AddLoggedUserNameToConsentRequest.DEFAULT_LOGGED_USER_NAME;
import static net.openid.conformance.openbanking_brasil.testmodules.support.consent.AddLoggedUserNameToConsentRequest.LOGGED_USER_NAME_CONFIG_PATH;

public class EnsureLoggedUserNameLengthIsValid extends AbstractCondition {

	public static final int MAX_LENGTH = 50;

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String loggedUserName = env.getString("config", LOGGED_USER_NAME_CONFIG_PATH);

		if (Strings.isNullOrEmpty(loggedUserName)) {
			log("No logged user name was provided in the test configuration, so the default will be sent",
				args("config_field", LOGGED_USER_NAME_CONFIG_PATH, "default", DEFAULT_LOGGED_USER_NAME));
			return env;
		}

		int length = loggedUserName.codePointCount(0, loggedUserName.length());

		if (length > MAX_LENGTH) {
			throw error("The logged user name configured in " + LOGGED_USER_NAME_CONFIG_PATH
					+ " is longer than the " + MAX_LENGTH + " characters the specification allows",
				args("config_field", LOGGED_USER_NAME_CONFIG_PATH,
					"name_length", length,
					"max_length", MAX_LENGTH));
		}

		logSuccess("The configured logged user name is within the maximum length",
			args("config_field", LOGGED_USER_NAME_CONFIG_PATH, "name_length", length, "max_length", MAX_LENGTH));

		return env;
	}
}
