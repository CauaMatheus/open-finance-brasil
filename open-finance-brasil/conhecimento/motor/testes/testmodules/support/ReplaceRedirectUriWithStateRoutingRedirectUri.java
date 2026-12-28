package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.yacs.staterouting.StateRouting;
import net.openid.conformance.testmodule.Environment;

public class ReplaceRedirectUriWithStateRoutingRedirectUri extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(strings = "redirect_uri")
	public Environment evaluate(Environment env) {
		String redirectUri = env.getString("config", StateRouting.CONFIG_KEY);
		if (Strings.isNullOrEmpty(redirectUri)) {
			throw error("The FVP did not provide a fixed redirect_uri for this test, so the authorization response cannot be routed back to it",
				args("config_key", StateRouting.CONFIG_KEY));
		}

		env.putString("redirect_uri", redirectUri);

		logSuccess("Using the FVP's fixed redirect_uri, the authorization response will be routed back to this test by its state",
			args("redirect_uri", redirectUri));
		return env;
	}
}
