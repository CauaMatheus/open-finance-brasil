package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;

public final class AuthServerApiResourceSupport {

	public static final String CERTIFICATION_URI_NOT_FOUND = "Not Found";

	public static final String CERTIFICATION_URI_DATE_GROUP = "certificationUriDate";

	private static final DateTimeFormatter URI_DATE_FORMAT =
		DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

	private static final DateTimeFormatter START_DATE_FORMAT =
		DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

	private static final List<String> PHASE_1_OPEN_DATA_PREFIXES = List.of("opendata-", "channels_", "discovery_");

	private static final String ADMIN_FAMILY_TYPE = "admin";

	private static final Map<String, String> SUBMISSIONS_PATH_EXCEPTIONS = Map.ofEntries(
		Map.entry("payments-consents", "payments"),
		Map.entry("payments-pix", "payments"),
		Map.entry("customers-business", "business"),
		Map.entry("customers-personal", "personal"),
		Map.entry("credit-cards-accounts", "credit-card"),
		Map.entry("unarranged-accounts-overdraft", "unarranged-overdraft"),
		Map.entry("payments-pix-recurring-payments", "automatic-payments"),
		Map.entry("payments-pix-recurring-payments-automatic", "automatic-payments"),
		Map.entry("payments-pix-recurring-payments-automatic-personal", "automatic-payments"),
		Map.entry("payments-pix-recurring-payments-automatic-business", "automatic-payments"),
		Map.entry("payments-recurring-consents", "automatic-payments"),
		Map.entry("payments-recurring-consents-automatic", "automatic-payments"),
		Map.entry("payments-recurring-consents-automatic-personal", "automatic-payments"),
		Map.entry("payments-recurring-consents-automatic-business", "automatic-payments")
	);

	private AuthServerApiResourceSupport() {
	}

	public static boolean isPhase1OpenDataFamily(String apiFamilyType) {
		if (apiFamilyType == null) {
			return false;
		}
		if (ADMIN_FAMILY_TYPE.equals(apiFamilyType)) {
			return true;
		}
		return PHASE_1_OPEN_DATA_PREFIXES.stream().anyMatch(apiFamilyType::startsWith);
	}

	public static String getApiFamilyType(JsonObject apiResource) {
		JsonElement familyType = apiResource.get("ApiFamilyType");
		if (familyType == null || familyType.isJsonNull()) {
			return null;
		}
		return OIDFJSON.getString(familyType);
	}

	public static String getCertificationUri(JsonObject apiResource) {
		JsonElement certificationUri = apiResource.get("ApiCertificationUri");
		if (certificationUri == null || certificationUri.isJsonNull()) {
			return null;
		}
		String value = OIDFJSON.getString(certificationUri);
		if (value.isBlank() || CERTIFICATION_URI_NOT_FOUND.equals(value.trim())) {
			return null;
		}
		return value;
	}

	public static boolean hasCertificationUri(JsonObject apiResource) {
		return getCertificationUri(apiResource) != null;
	}

	public static String resolveSubmissionsPath(String apiFamilyType) {
		return SUBMISSIONS_PATH_EXCEPTIONS.getOrDefault(apiFamilyType, apiFamilyType);
	}

	public static Integer resolveMajorVersion(JsonObject apiResource) {
		JsonElement apiVersion = apiResource.get("ApiVersion");
		if (apiVersion == null || apiVersion.isJsonNull()) {
			return null;
		}
		String value = OIDFJSON.getString(apiVersion).trim();
		if (value.isEmpty() || !Character.isDigit(value.charAt(0))) {
			return null;
		}
		return Character.getNumericValue(value.charAt(0));
	}

	public static String buildCertificationUriRegex(String submissionsPath, int majorVersion) {
		String submissionsRoot = "(?:"
			+ "https:\\/\\/github\\.com\\/OpenBanking-Brasil\\/conformance\\/(?:blob|raw)\\/main\\/submissions\\/functional\\/"
			+ "|"
			+ "https:\\/\\/raw\\.githubusercontent\\.com\\/OpenBanking-Brasil\\/conformance\\/refs\\/heads\\/main\\/submissions\\/functional\\/"
			+ ")";
		return String.format(
			"%s(%s\\/)(%d\\.\\d\\.\\d)(.*)(?<%s>([0-2][1-9]|[1-3]0|31)-(0[1-9]|1[0-2])-(20)\\d{2})((\\.zip)|(\\.json))",
			submissionsRoot, submissionsPath, majorVersion, CERTIFICATION_URI_DATE_GROUP);
	}

	public static LocalDate parseCertificationUriDate(Matcher matcher) {
		return parseDate(matcher.group(CERTIFICATION_URI_DATE_GROUP), URI_DATE_FORMAT);
	}

	public static LocalDate parseCertificationStartDate(String value) {
		return parseDate(value, START_DATE_FORMAT);
	}

	private static LocalDate parseDate(String value, DateTimeFormatter formatter) {
		if (value == null) {
			return null;
		}
		try {
			return LocalDate.parse(value.trim(), formatter);
		} catch (DateTimeParseException e) {
			return null;
		}
	}
}