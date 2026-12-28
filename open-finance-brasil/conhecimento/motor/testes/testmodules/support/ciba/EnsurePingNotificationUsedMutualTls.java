package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

public class EnsurePingNotificationUsedMutualTls extends AbstractCondition {

	public static final String CERTIFICATE_ENV_KEY = "ciba_ping_client_certificate";

	static final String CERTIFICATE_HEADER = "x-ssl-cert";
	static final String ALB_CERTIFICATE_HEADER = "x-amzn-mtls-clientcert";
	static final String VERIFY_HEADER = "x-ssl-verify";

	private static final String HEADERS = "headers.";
	private static final List<String> MEANS_ABSENT = List.of("", "null", "(null)");

	@Override
	@PreEnvironment(required = "client_request")
	@PostEnvironment(strings = CERTIFICATE_ENV_KEY)
	public Environment evaluate(Environment env) {
		String certificate = presented(env.getString("client_request", HEADERS + CERTIFICATE_HEADER));

		if (certificate == null) {
			certificate = presented(loadBalancerCertificate(env));
		}

		if (certificate == null) {
			throw error("The holder delivered the ping notification without a client certificate, so mutual TLS "
					+ "was not established on the notification endpoint. Open Finance Brasil requires the client "
					+ "notification endpoint to be protected by mutual TLS, so the holder must present its "
					+ "transport certificate when it delivers the ping.",
				args("x_ssl_verify", Strings.nullToEmpty(env.getString("client_request", HEADERS + VERIFY_HEADER))));
		}

		env.putString(CERTIFICATE_ENV_KEY, certificate);

		logSuccess("The holder presented a client certificate when it delivered the ping notification, so the "
			+ "notification endpoint was reached over mutual TLS");

		return env;
	}

	private String presented(String header) {
		if (header == null) {
			return null;
		}

		String trimmed = header.trim();

		return MEANS_ABSENT.contains(trimmed.toLowerCase(Locale.ROOT)) ? null : trimmed;
	}

	private String loadBalancerCertificate(Environment env) {
		String header = env.getString("client_request", HEADERS + ALB_CERTIFICATE_HEADER);

		if (header == null) {
			return null;
		}

		try {
			return URLDecoder.decode(header, StandardCharsets.UTF_8);
		} catch (IllegalArgumentException e) {
			throw error("The ping notification carried a client certificate that is not valid URL encoded text, "
					+ "so the certificate the holder presented could not be read.", e,
				args("header", ALB_CERTIFICATE_HEADER));
		}
	}
}
