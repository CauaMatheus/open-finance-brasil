package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class RestoreAccessTokenMapping extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		String mappedTo = env.getString(RememberAccessTokenMapping.REMEMBERED_MAPPING);
		env.unmapKey("access_token");
		if (mappedTo == null) {
			logSuccess("The access token stays in its own slot");
			return env;
		}
		env.mapKey("access_token", mappedTo);
		env.removeNativeValue(RememberAccessTokenMapping.REMEMBERED_MAPPING);
		logSuccess("Redirected the access token back to its previous slot", args("slot", mappedTo));
		return env;
	}
}
