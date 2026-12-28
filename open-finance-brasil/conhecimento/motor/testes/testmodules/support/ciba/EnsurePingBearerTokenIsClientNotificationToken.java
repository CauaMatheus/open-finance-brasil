package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.as.VerifyBearerTokenHeaderCallback;
import net.openid.conformance.testmodule.Environment;

/**
 * Records a successful bearer token check in the environment, so the notification endpoint can answer a ping
 * carrying the wrong token with 401 while the ping is still open.
 */
public class EnsurePingBearerTokenIsClientNotificationToken extends VerifyBearerTokenHeaderCallback {

	public static final String VERIFIED_ENV_KEY = "ciba_ping_bearer_token_verified";

	@Override
	@PreEnvironment(required = "notification_callback", strings = "client_notification_token")
	@PostEnvironment(strings = VERIFIED_ENV_KEY)
	public Environment evaluate(Environment env) {
		super.evaluate(env);

		env.putString(VERIFIED_ENV_KEY, "true");

		return env;
	}
}
