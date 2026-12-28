package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class RememberAccessTokenMapping extends AbstractCondition {

	public static final String REMEMBERED_MAPPING = "remembered_access_token_mapping";

	@Override
	public Environment evaluate(Environment env) {
		if (!env.isKeyMapped("access_token")) {
			env.removeNativeValue(REMEMBERED_MAPPING);
			logSuccess("The access token is not redirected to another slot");
			return env;
		}
		String mappedTo = env.getEffectiveKey("access_token");
		env.putString(REMEMBERED_MAPPING, mappedTo);
		logSuccess("Remembered the slot the access token is redirected to", args("slot", mappedTo));
		return env;
	}
}
