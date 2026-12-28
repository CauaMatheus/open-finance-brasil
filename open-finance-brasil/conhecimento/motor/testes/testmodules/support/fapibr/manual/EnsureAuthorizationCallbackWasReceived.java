package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class EnsureAuthorizationCallbackWasReceived extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {

		Long callbackTime = env.getLong(CheckCallbackReceivedBeforeRequestUriExpiry.CALLBACK_TIME_KEY);

		if (callbackTime == null) {
			throw error("The rejection expected after the second opening did not reach the client redirect URI. " +
				"This run cannot tell an Authorization Server that failed to reject the reused request_uri from a tester who opened the link before authenticating. Please repeat the test");
		}

		logSuccess("A response from the authorization server reached the client redirect URI",
			args(CheckCallbackReceivedBeforeRequestUriExpiry.CALLBACK_TIME_KEY, callbackTime));

		return env;
	}

}
