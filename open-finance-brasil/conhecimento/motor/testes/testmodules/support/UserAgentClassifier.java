package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;

import java.util.Locale;

/**
 * Best-effort classification of the device type behind an HTTP {@code User-Agent} header.
 *
 * <p>Used to make redirect-journey log lines more readable (e.g. noting whether the user
 * returned from the authorization endpoint on a computer or a phone). The classification is
 * deliberately coarse and heuristic — it is informational only and never drives test results.
 */
public final class UserAgentClassifier {

	public enum DeviceType {
		COMPUTER("computer"),
		PHONE("phone"),
		UNKNOWN("unknown");

		private final String label;

		DeviceType(String label) {
			this.label = label;
		}

		public String getLabel() {
			return label;
		}
	}

	private UserAgentClassifier() {
	}

	/**
	 * Classify the device behind a User-Agent string.
	 *
	 * @param userAgent the raw {@code User-Agent} header value, may be null or empty
	 * @return {@link DeviceType#PHONE} when the UA looks like a phone, {@link DeviceType#UNKNOWN}
	 *     when the UA is missing/blank, otherwise {@link DeviceType#COMPUTER}
	 */
	public static DeviceType classify(String userAgent) {
		if (Strings.isNullOrEmpty(userAgent) || userAgent.isBlank()) {
			return DeviceType.UNKNOWN;
		}
		String ua = userAgent.toLowerCase(Locale.ROOT);
		if (ua.contains("mobile")
			|| ua.contains("iphone")
			|| ua.contains("ipod")
			|| ua.contains("windows phone")) {
			return DeviceType.PHONE;
		}
		return DeviceType.COMPUTER;
	}
}
