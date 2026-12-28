package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * Failure messages for an empty authorization response fragment, picked from the ALB
 * attributes recorded by {@link ExtractAlbAuthenticationAttributes} when available.
 */
public final class EmptyAuthorizationFragmentError {

	private static final String GENERIC_MESSAGE =
		"Authorization response fragment is empty. " +
		"Ensure the mobile browser is authenticated to FVP before starting the test. " +
		"If the issue persists, close all FVP tabs, restart the browser, log in again, " +
		"and rescan the QR Code - or use a private/incognito tab.";

	private static final String NO_PRIOR_SESSION_MESSAGE =
		"Authorization response fragment is empty: the browser that returned from the " +
		"authorization server had no previous FVP session, so it was probably not logged " +
		"in and the forced login discarded the fragment. Log in to the FVP in the browser " +
		"that completes the consent journey (on mobile, before scanning the QR code), then " +
		"run the test again.";

	private static final String RELOGIN_MESSAGE =
		"Authorization response fragment is empty: the browser's FVP login most likely " +
		"expired during the consent journey, and the forced re-login discarded the " +
		"fragment. Logins last 10 minutes from the moment you log in on that browser - " +
		"log in again right before scanning the QR code and complete the journey within " +
		"that window.";

	private static final String NOT_SENT_MESSAGE =
		"Authorization response fragment is empty even though the browser's FVP login was " +
		"still valid when it returned, so nothing was discarded on the FVP side: the " +
		"authorization server most likely redirected back without the expected parameters " +
		"in the URL fragment.";

	private static final String PRIOR_SESSION_MESSAGE =
		"Authorization response fragment is empty, although the returning browser was " +
		"already logged in to the FVP. The FVP login probably expired during the consent " +
		"journey (logins last 10 minutes from the moment you log in on that browser - " +
		"log in again right before scanning the QR code), but the authorization server " +
		"may also have left the expected parameters out of the redirect.";

	private EmptyAuthorizationFragmentError() {
	}

	public static String message() {
		return GENERIC_MESSAGE;
	}

	public static String messageFor(JsonObject albAuthentication) {
		if (!getBoolean(albAuthentication, "alb_authenticated")) {
			return GENERIC_MESSAGE;
		}
		if (!getBoolean(albAuthentication, "prior_fvp_session")) {
			return NO_PRIOR_SESSION_MESSAGE;
		}
		return switch (getString(albAuthentication, "alb_reauthenticated")) {
			case "true" -> RELOGIN_MESSAGE;
			case "false" -> NOT_SENT_MESSAGE;
			default -> PRIOR_SESSION_MESSAGE;
		};
	}

	private static boolean getBoolean(JsonObject object, String key) {
		if (object == null) {
			return false;
		}
		JsonElement value = object.get(key);
		return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()
			&& OIDFJSON.getBoolean(value);
	}

	private static String getString(JsonObject object, String key) {
		if (object == null) {
			return "";
		}
		JsonElement value = object.get(key);
		if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
			return "";
		}
		return OIDFJSON.getString(value);
	}
}
