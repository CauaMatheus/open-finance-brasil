package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ValidateAuthServerApiFamilyCompleteness extends AbstractCondition {

	private static final String ACCOUNTS_FAMILY_TYPE = "accounts";

	private static final String REASON_FAMILY_INCOMPLETE = "FamilyComplete is set to False";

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

			if (!AuthServerApiResourceSupport.hasCertificationUri(apiResource)) {
				log("Skipping API family with no functional certification URI registered",
					args("ApiFamilyType", apiFamilyType));
				continue;
			}

			validated++;
			validateFamilyCompleteness(apiResource, apiFamilyType);
		}

		if (failedResources > 0) {
			throw error(String.format(
					"API family completeness validation failed for %d of the %d API resources validated. API families affected: %s. Reasons: %s",
					failedResources, validated, String.join(", ", affectedFamilies), String.join("; ", reasons)),
				args("api_families_validated", validated,
					"api_families_affected", affectedFamilies,
					"reasons", reasons));
		}

		logSuccess("All the required endpoints of the certified API families have been registered",
			args("api_families_validated", validated));

		return env;
	}

	private void validateFamilyCompleteness(JsonObject apiResource, String apiFamilyType) {
		JsonElement familyCompleteElement = apiResource.get("FamilyComplete");
		if (familyCompleteElement == null || familyCompleteElement.isJsonNull()) {
			logSuccess("FamilyComplete is not set to False for the API family",
				args("ApiFamilyType", apiFamilyType));
			return;
		}

		if (OIDFJSON.getBoolean(familyCompleteElement)) {
			logSuccess("ApiResource family is complete", args("ApiFamilyType", apiFamilyType));
			return;
		}

		if (ACCOUNTS_FAMILY_TYPE.equals(apiFamilyType)) {
			validateAccountsFamilyCompleteness(apiResource);
			return;
		}

		recordFailure(apiFamilyType, REASON_FAMILY_INCOMPLETE);
		logFailure("ApiResource family is not complete", args("ApiFamilyType", apiFamilyType));
	}

	private void validateAccountsFamilyCompleteness(JsonObject apiResource) {
		Map<String, String> expectedEndpoints = AccountsApiSwaggerEndpoints.endpointRegexByPath();
		if (expectedEndpoints.isEmpty()) {
			throw error("Could not read the expected accounts endpoints from the accounts swagger",
				args("swagger", AccountsApiSwaggerEndpoints.SWAGGER_RESOURCE));
		}

		List<String> registeredEndpoints = getRegisteredEndpoints(apiResource);
		List<String> missingEndpoints = new ArrayList<>();

		for (Map.Entry<String, String> expected : expectedEndpoints.entrySet()) {
			boolean registered = registeredEndpoints.stream().anyMatch(endpoint -> endpoint.matches(expected.getValue()));
			if (!registered) {
				missingEndpoints.add(expected.getKey());
			}
		}

		if (missingEndpoints.equals(List.of(AccountsApiSwaggerEndpoints.RESERVED_BALANCES))) {
			logSuccess("The accounts API family is not complete but the only endpoint not registered is the optional reserved-balances, "
					+ "which is not required for institutions that do not offer reserved balances",
				args("ApiFamilyType", ACCOUNTS_FAMILY_TYPE, "registered_endpoints", registeredEndpoints));
			return;
		}

		if (missingEndpoints.isEmpty()) {
			String reason = "the accounts API family has FamilyComplete set to False but every expected endpoint is registered";
			recordFailure(ACCOUNTS_FAMILY_TYPE, reason);
			logFailure(reason, args("ApiFamilyType", ACCOUNTS_FAMILY_TYPE,
				"registered_endpoints", registeredEndpoints));
			return;
		}

		String reason = String.format(
			"the accounts API family has endpoints not registered that are not limited to the optional reserved-balances: %s",
			String.join(", ", missingEndpoints));
		recordFailure(ACCOUNTS_FAMILY_TYPE, reason);
		logFailure("The accounts API family is missing required endpoints",
			args("ApiFamilyType", ACCOUNTS_FAMILY_TYPE, "missing_endpoints", missingEndpoints,
				"registered_endpoints", registeredEndpoints));
	}

	private List<String> getRegisteredEndpoints(JsonObject apiResource) {
		List<String> endpoints = new ArrayList<>();
		JsonArray apiDiscoveryEndpoints = apiResource.getAsJsonArray("ApiDiscoveryEndpoints");
		if (apiDiscoveryEndpoints == null) {
			return endpoints;
		}
		for (JsonElement entry : apiDiscoveryEndpoints) {
			JsonElement apiEndpoint = entry.getAsJsonObject().get("ApiEndpoint");
			if (apiEndpoint != null && !apiEndpoint.isJsonNull()) {
				endpoints.add(OIDFJSON.getString(apiEndpoint));
			}
		}
		return endpoints;
	}

	private void recordFailure(String apiFamilyType, String reason) {
		failedResources++;
		affectedFamilies.add(String.valueOf(apiFamilyType));
		reasons.add(reason);
	}
}