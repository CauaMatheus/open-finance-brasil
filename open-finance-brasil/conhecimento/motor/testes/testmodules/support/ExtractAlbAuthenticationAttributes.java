package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.yacs.AlbSessionTokenCache;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * Records the traces the FVP load balancer leaves on the authorization callback.
 * JSESSIONID is only ever set by a pod response, so its presence proves the returning
 * browser reached the FVP before the redirect; its absence means it was never logged in.
 * alb_reauthenticated compares the callback's ALB access token with the last one this
 * browser presented outside the callback: "false" means the ALB forwarded the callback
 * untouched, so it cannot have discarded the fragment.
 */
public class ExtractAlbAuthenticationAttributes extends AbstractCondition {

	private static final String COOKIE_HEADER = "cookie";
	private static final String IDENTITY_HEADER = "x-amzn-oidc-identity";
	private static final String ACCESS_TOKEN_HEADER = "x-amzn-oidc-accesstoken";
	private static final String AUTH_NONCE_COOKIE = "AWSALBAuthNonce";
	private static final String APP_SESSION_COOKIE = "JSESSIONID";

	@Override
	@PreEnvironment(required = "callback_headers")
	@PostEnvironment(required = "alb_authentication")
	public Environment evaluate(Environment env) {
		JsonObject headers = env.getObject("callback_headers");
		String appSessionId = appSessionCookieValue(headers);

		JsonObject attributes = new JsonObject();
		attributes.addProperty("alb_authenticated", isAuthenticatedByAlb(headers));
		attributes.addProperty("alb_auth_nonce_present", hasAuthNonce(headers));
		attributes.addProperty("prior_fvp_session", appSessionId != null);
		attributes.addProperty("alb_reauthenticated", reauthenticated(headers, appSessionId));
		env.putObject("alb_authentication", attributes);

		logSuccess("Extracted ALB authentication attributes from the authorization callback", attributes);
		return env;
	}

	private static String reauthenticated(JsonObject headers, String appSessionId) {
		String accessToken = headerValue(headers, ACCESS_TOKEN_HEADER);
		if (appSessionId == null || Strings.isNullOrEmpty(accessToken)) {
			return "unknown";
		}
		String lastSeenHash = AlbSessionTokenCache.lastSeenTokenHash(appSessionId);
		if (lastSeenHash == null) {
			return "unknown";
		}
		return lastSeenHash.equals(AlbSessionTokenCache.hash(accessToken)) ? "false" : "true";
	}

	private static boolean isAuthenticatedByAlb(JsonObject headers) {
		return !Strings.isNullOrEmpty(headerValue(headers, IDENTITY_HEADER));
	}

	private static boolean hasAuthNonce(JsonObject headers) {
		String cookies = headerValue(headers, COOKIE_HEADER);
		return !Strings.isNullOrEmpty(cookies) && cookies.contains(AUTH_NONCE_COOKIE);
	}

	private static String appSessionCookieValue(JsonObject headers) {
		String cookies = headerValue(headers, COOKIE_HEADER);
		if (Strings.isNullOrEmpty(cookies)) {
			return null;
		}
		for (String cookie : cookies.split(";")) {
			String trimmed = cookie.trim();
			if (trimmed.startsWith(APP_SESSION_COOKIE + "=")) {
				return trimmed.substring(APP_SESSION_COOKIE.length() + 1);
			}
		}
		return null;
	}

	private static String headerValue(JsonObject headers, String name) {
		JsonElement value = headers.get(name);
		if (value == null || value.isJsonNull()) {
			return null;
		}
		if (value.isJsonArray()) {
			StringBuilder joined = new StringBuilder();
			for (JsonElement element : value.getAsJsonArray()) {
				String text = asString(element);
				if (text != null) {
					joined.append(text).append("; ");
				}
			}
			return joined.toString();
		}
		return asString(value);
	}

	private static String asString(JsonElement element) {
		if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
			return null;
		}
		return OIDFJSON.getString(element);
	}
}
