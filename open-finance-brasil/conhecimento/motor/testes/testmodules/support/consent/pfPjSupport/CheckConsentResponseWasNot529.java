package net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class CheckConsentResponseWasNot529 extends AbstractCondition {

	public static final String ENV_KEY = "consent_response_was_not_529";

	@Override
	public Environment evaluate(Environment env) {
		Integer status = env.getInteger("consent_endpoint_response_full", "status");
		if (status == null) {
			env.putBoolean(ENV_KEY, true);
			log("No response was received from the consents endpoint, the call will not be retried");
			return env;
		}

		if (status == 529) {
			env.putBoolean(ENV_KEY, false);
			log("The consents endpoint returned a 529, so the call will be retried unless this was the last attempt",
				args("status", status));
			return env;
		}

		env.putBoolean(ENV_KEY, true);
		logSuccess("The consents endpoint returned a status other than 529", args("status", status));
		return env;
	}
}
