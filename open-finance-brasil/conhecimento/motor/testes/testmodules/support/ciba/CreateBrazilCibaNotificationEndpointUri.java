package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

/**
 * Derives the CIBA ping notification endpoint from {@code base_mtls_url}, which already carries the
 * {@code /test-mtls/a/<alias>} path the suite serves mTLS on.
 * <p>
 * The upstream {@code CreateCIBANotificationEndpointUri} cannot be used: it builds the endpoint on the plain
 * {@code base_url}, and Open Finance Brasil requires the notification endpoint to be mTLS protected.
 * {@code software_api_webhook_uri} cannot be used either, even though the directory issued it - it names the
 * suite's base hostname, and {@code TestDispatcher} rejects {@code /test-mtls} requests that arrive there.
 */
public class CreateBrazilCibaNotificationEndpointUri extends AbstractCondition {

	public static final String NOTIFICATION_PATH = "cb";
	public static final String NOTIFICATION_URI_ENV_KEY = "notification_uri";

	private static final String BASE_MTLS_URL_ENV_KEY = "base_mtls_url";

	@Override
	@PreEnvironment(strings = BASE_MTLS_URL_ENV_KEY)
	@PostEnvironment(strings = NOTIFICATION_URI_ENV_KEY)
	public Environment evaluate(Environment env) {
		String baseMtlsUrl = env.getString(BASE_MTLS_URL_ENV_KEY);

		if (Strings.isNullOrEmpty(baseMtlsUrl)) {
			throw error("No MTLS base URL found to derive the notification endpoint from");
		}

		String base = baseMtlsUrl.endsWith("/") ? baseMtlsUrl.substring(0, baseMtlsUrl.length() - 1) : baseMtlsUrl;
		String notificationUri = base + "/" + NOTIFICATION_PATH;

		env.putString(NOTIFICATION_URI_ENV_KEY, notificationUri);

		logSuccess("Created the CIBA ping notification endpoint URI",
			args(NOTIFICATION_URI_ENV_KEY, notificationUri));

		return env;
	}
}
