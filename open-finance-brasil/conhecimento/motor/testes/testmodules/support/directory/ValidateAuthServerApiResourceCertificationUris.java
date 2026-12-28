package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateAuthServerApiResourceCertificationUris extends AbstractCondition {

	private static final String REASON_START_DATE_NULL = "CertificationStartDate is null";

	private static final String REASON_VERSION_INVALID = "ApiVersion is missing or not numeric";

	private static final String REASON_STRUCTURE = "ApiCertificationUri does not follow the expected structure";

	private static final String REASON_URI_DATE_INVALID = "the date in the ApiCertificationUri is not a valid calendar date";

	private static final String REASON_START_DATE_INVALID = "CertificationStartDate is not a valid dd/MM/yyyy date";

	private static final String REASON_START_DATE_BEFORE_URI_DATE =
		"CertificationStartDate is earlier than the date in the ApiCertificationUri";

	private final Set<String> affectedFamilies = new LinkedHashSet<>();

	private final Set<String> reasons = new LinkedHashSet<>();

	private int failedResources;

	@Override
	@PreEnvironment(required = "authorisation_server")
	public Environment evaluate(Environment env) {
		JsonObject authorisationServer = env.getObject("authorisation_server");
		JsonArray apiResources = authorisationServer.getAsJsonArray("ApiResources");

		if (apiResources == null || apiResources.isEmpty()) {
			logSuccess("No ApiResources found, stopping validation");
			return env;
		}

		int validated = 0;

		for (JsonElement entry : apiResources) {
			JsonObject apiResource = entry.getAsJsonObject();
			String apiFamilyType = AuthServerApiResourceSupport.getApiFamilyType(apiResource);

			if (AuthServerApiResourceSupport.isPhase1OpenDataFamily(apiFamilyType)) {
				log("Skipping Phase 1 open data API family", args("ApiFamilyType", apiFamilyType));
				continue;
			}

			String certificationUri = AuthServerApiResourceSupport.getCertificationUri(apiResource);
			if (certificationUri == null) {
				log("Skipping API family with no functional certification URI registered",
					args("ApiFamilyType", apiFamilyType));
				continue;
			}

			validated++;
			validateCertificationUri(apiResource, apiFamilyType, certificationUri);
		}

		if (failedResources > 0) {
			throw error(String.format(
					"Functional certification URI validation failed for %d of the %d API resources validated. API families affected: %s. Reasons: %s",
					failedResources, validated, String.join(", ", affectedFamilies), String.join("; ", reasons)),
				args("api_families_validated", validated,
					"api_families_affected", affectedFamilies,
					"reasons", reasons));
		}

		logSuccess("All the functional certification URIs registered follow the expected structure",
			args("api_families_validated", validated));

		return env;
	}

	private void validateCertificationUri(JsonObject apiResource, String apiFamilyType, String certificationUri) {
		JsonElement certificationStartDate = apiResource.get("CertificationStartDate");
		if (certificationStartDate == null || certificationStartDate.isJsonNull()) {
			recordFailure(apiFamilyType, REASON_START_DATE_NULL);
			logFailure("CertificationStartDate is null",
				args("ApiFamilyType", apiFamilyType, "ApiResource", apiResource));
			return;
		}
		String certificationStartDateValue = OIDFJSON.getString(certificationStartDate);

		Integer majorVersion = AuthServerApiResourceSupport.resolveMajorVersion(apiResource);
		if (majorVersion == null) {
			recordFailure(apiFamilyType, REASON_VERSION_INVALID);
			logFailure("ApiVersion is missing or not numeric",
				args("ApiFamilyType", apiFamilyType, "ApiResource", apiResource));
			return;
		}

		String submissionsPath = AuthServerApiResourceSupport.resolveSubmissionsPath(apiFamilyType);
		String regex = AuthServerApiResourceSupport.buildCertificationUriRegex(submissionsPath, majorVersion);

		Matcher matcher = Pattern.compile(regex).matcher(certificationUri);
		if (!matcher.matches()) {
			recordFailure(apiFamilyType, REASON_STRUCTURE);
			logFailure("ApiCertificationUri does not match the expected structure",
				args("ApiFamilyType", apiFamilyType, "submissions_path", submissionsPath,
					"regex", regex, "actual", certificationUri, "api_resource", apiResource));
			return;
		}

		logSuccess("ApiCertificationUri matches the expected structure",
			args("ApiFamilyType", apiFamilyType, "submissions_path", submissionsPath,
				"regex", regex, "actual", certificationUri));

		validateCertificationDates(apiFamilyType, certificationUri, certificationStartDateValue, matcher);
	}

	private void validateCertificationDates(String apiFamilyType, String certificationUri,
											String certificationStartDateValue, Matcher matcher) {
		LocalDate uriDate = AuthServerApiResourceSupport.parseCertificationUriDate(matcher);
		if (uriDate == null) {
			recordFailure(apiFamilyType, REASON_URI_DATE_INVALID);
			logFailure("The date in the ApiCertificationUri is not a valid calendar date",
				args("ApiFamilyType", apiFamilyType, "actual", certificationUri));
			return;
		}

		LocalDate startDate = AuthServerApiResourceSupport.parseCertificationStartDate(certificationStartDateValue);
		if (startDate == null) {
			recordFailure(apiFamilyType, REASON_START_DATE_INVALID);
			logFailure("CertificationStartDate is not a valid dd/MM/yyyy date",
				args("ApiFamilyType", apiFamilyType, "CertificationStartDate", certificationStartDateValue));
			return;
		}

		if (startDate.isBefore(uriDate)) {
			recordFailure(apiFamilyType, REASON_START_DATE_BEFORE_URI_DATE);
			logFailure("CertificationStartDate is earlier than the date in the ApiCertificationUri",
				args("ApiFamilyType", apiFamilyType, "CertificationStartDate", certificationStartDateValue,
					"date_from_uri", uriDate.toString(), "actual", certificationUri));
			return;
		}

		logSuccess("The ApiCertificationUri date is consistent with the CertificationStartDate",
			args("ApiFamilyType", apiFamilyType, "CertificationStartDate", certificationStartDateValue,
				"date_from_uri", uriDate.toString()));
	}

	private void recordFailure(String apiFamilyType, String reason) {
		failedResources++;
		affectedFamilies.add(String.valueOf(apiFamilyType));
		reasons.add(reason);
	}
}