package net.openid.conformance.extensions.yacs.pcm;

import java.util.regex.Pattern;

public final class PcmLog {

	public static final String MARKER = "PCM_INTEGRATION_FAILURE";

	private static final Pattern NEWLINES = Pattern.compile("[\\r\\n]+");

	public enum Reason {
		// PCM call failures
		PCM_TOKEN_ERROR,
		PCM_AUTH_ERROR,
		PCM_HTTP_ERROR,
		PCM_NETWORK_ERROR,
		// participant response issues
		PARTICIPANT_UNEXPECTED_FORMAT,
		PARTICIPANT_MISSING_FIELD,
		// FVP-internal errors
		FVP_PARSE_ERROR,
		FVP_INTERNAL_ERROR,
		FVP_SAVE_FAILURE
	}

	private PcmLog() {
	}

	public static Reason classifyHttpStatus(int status) {
		return (status == 401 || status == 403) ? Reason.PCM_AUTH_ERROR : Reason.PCM_HTTP_ERROR;
	}

	public static String format(Reason reason, PcmEvent event, String detail) {
		if (event == null) {
			return format(reason, null, null, null, null, detail);
		}
		return format(reason, event.getTestModuleName(), event.getEndpoint(),
			event.getHttpMethod(), event.getFapiInteractionId(), detail);
	}

	public static String format(Reason reason, String testModule, String endpoint,
			String method, String fapiInteractionId, String detail) {
		return MARKER
			+ " reason=" + reason
			+ " testModule=" + field(testModule)
			+ " endpoint=" + field(endpoint)
			+ " method=" + field(method)
			+ " fapiInteractionId=" + field(fapiInteractionId)
			+ " detail=" + field(detail);
	}

	private static String field(String value) {
		if (value == null || value.isEmpty()) {
			return "-";
		}
		return NEWLINES.matcher(value).replaceAll(" ");
	}
}
