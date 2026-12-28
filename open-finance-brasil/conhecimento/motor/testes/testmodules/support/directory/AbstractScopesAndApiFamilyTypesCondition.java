package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public abstract class AbstractScopesAndApiFamilyTypesCondition extends AbstractCondition {

	private static final String MAINTENANCE_ALERT_PREFIX = "MAINTENANCE ALERT: ";

	private static final Set<String> KNOWN_NON_ECOSYSTEM_SCOPES = Set.of(
		"openid", "profile", "email", "address", "phone", "offline_access",
		"web-origins", "roles", "acr", "payroll-credit-portability"
	);

	protected List<String> getSupportedScopes(Environment env) {
		JsonElement scopesSupportedJson = Optional.ofNullable(
			env.getElementFromObject("server", "scopes_supported")
		).orElseThrow(() -> error("scopes_supported field missing from server response"));

		List<String> supportedScopesFromServer = new Gson()
			.fromJson(scopesSupportedJson, new TypeToken<List<String>>() {
			}.getType());

		log("All the scopes supported have been extracted from the well-known",
			args("scopes_supported", supportedScopesFromServer));

		return supportedScopesFromServer;
	}

	protected List<String> getDistinctApiFamilyTypes(Environment env) {
		JsonArray apiResources = Optional.ofNullable(
			env.getElementFromObject("authorisation_server", "ApiResources")
		).orElseThrow(() -> error("ApiResources field missing from authorisation server")).getAsJsonArray();

		List<String> distinctApiFamilyTypesFromServer = StreamSupport.stream(apiResources.spliterator(), false)
			.map(JsonElement::getAsJsonObject)
			.map(resource -> resource.get("ApiFamilyType"))
			.map(OIDFJSON::getString)
			.distinct()
			.collect(Collectors.toList());

		log("All the API family types have been extracted from the authorisation server",
			args("API family types", distinctApiFamilyTypesFromServer));

		return distinctApiFamilyTypesFromServer;
	}

	protected void logUnmappedApiFamilyType(String apiFamilyType) {
		if (KNOWN_NON_ECOSYSTEM_SCOPES.contains(apiFamilyType)) {
			return;
		}

		log(MAINTENANCE_ALERT_PREFIX + "API family type registered in the Directory has no scope mapped to it in ScopeToApiFamilyTypeMap",
			args("API family type", apiFamilyType));
	}

	protected void logUnmappedScopeIfEcosystemCandidate(String scope) {
		if (KNOWN_NON_ECOSYSTEM_SCOPES.contains(scope)) {
			return;
		}

		log(MAINTENANCE_ALERT_PREFIX + "Scope supported in the well-known has no API family type mapped to it in ScopeToApiFamilyTypeMap",
			args("scope", scope));
	}
}
