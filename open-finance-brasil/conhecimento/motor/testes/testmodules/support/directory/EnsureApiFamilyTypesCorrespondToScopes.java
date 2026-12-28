package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.ArrayList;
import java.util.List;

public class EnsureApiFamilyTypesCorrespondToScopes extends AbstractScopesAndApiFamilyTypesCondition {

	@Override
	@PreEnvironment(required = {"server", "authorisation_server"})
	public Environment evaluate(Environment env) {
		List<String> supportedScopesFromServer = getSupportedScopes(env);
		List<String> distinctApiFamilyTypesFromServer = getDistinctApiFamilyTypes(env);

		List<String> failures = new ArrayList<>();

		for (String apiFamilyType : distinctApiFamilyTypesFromServer) {
			String expectedScope = ScopeToApiFamilyTypeMap.getScopeForFamilyType(apiFamilyType);
			if (expectedScope == null || expectedScope.isEmpty()) {
				log("Skipping scope validation for API family type, no scope is mapped to it",
					args("API family type", apiFamilyType));
				logUnmappedApiFamilyType(apiFamilyType);
				continue;
			}

			if (supportedScopesFromServer.contains(expectedScope)) {
				logSuccess("API family type registered has its corresponding scope supported in the well-known",
					args("API family type", apiFamilyType, "scope", expectedScope));
				continue;
			}

			failures.add(String.format("%s (missing scope: %s)", apiFamilyType, expectedScope));
			logFailure("The API family type registered does not have a corresponding scope supported in the well-known",
				args("API family type", apiFamilyType, "missing scope", expectedScope,
					"scopes supported", supportedScopesFromServer));
		}

		if (!failures.isEmpty()) {
			throw error(String.format(
					"%d API family type(s) registered in the Authorisation Server do not have their corresponding scope supported in the well-known: %s",
					failures.size(), String.join(", ", failures)),
				args("scopes_supported", supportedScopesFromServer,
					"API family types", distinctApiFamilyTypesFromServer,
					"api_families_affected", failures));
		}

		logSuccess("All API family types registered have their corresponding scopes supported in the well-known",
			args("scopes_supported", supportedScopesFromServer,
				"API family types", distinctApiFamilyTypesFromServer));

		return env;
	}
}