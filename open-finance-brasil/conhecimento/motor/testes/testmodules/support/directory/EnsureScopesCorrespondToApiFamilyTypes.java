package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.ArrayList;
import java.util.List;

public class EnsureScopesCorrespondToApiFamilyTypes extends AbstractScopesAndApiFamilyTypesCondition {

	@Override
	@PreEnvironment(required = {"server", "authorisation_server"})
	public Environment evaluate(Environment env) {
		List<String> supportedScopesFromServer = getSupportedScopes(env);
		List<String> distinctApiFamilyTypesFromServer = getDistinctApiFamilyTypes(env);

		List<String> failures = new ArrayList<>();

		for (String scope : supportedScopesFromServer) {
			if (ScopeToApiFamilyTypeMap.SCOPES_WITHOUT_API_FAMILY_TYPES.contains(scope)
				|| ScopeToApiFamilyTypeMap.MANDATORY_SCOPES.contains(scope)) {
				continue;
			}

			ScopeToApiFamilyTypeMap.FamilyTypeRule familyTypeRule = ScopeToApiFamilyTypeMap.ruleForScope(scope);
			if (familyTypeRule == null) {
				log("Skipping API family validation for scope, no API family type is mapped to it",
					args("scope", scope));
				logUnmappedScopeIfEcosystemCandidate(scope);
				continue;
			}

			List<String> missingExpectedFamilyTypes = familyTypeRule.validate(distinctApiFamilyTypesFromServer);
			if (missingExpectedFamilyTypes.isEmpty()) {
				logSuccess("Scope supported has its corresponding API family type registered",
					args("scope", scope, "expected API family types", familyTypeRule.toString()));
				continue;
			}

			failures.add(String.format("%s (missing: %s)", scope, String.join(", ", missingExpectedFamilyTypes)));
			logFailure("The scope supported does not have a corresponding API family type registered in the Authorisation Server",
				args("scope", scope, "Missing Family Types", missingExpectedFamilyTypes,
					"API family types", distinctApiFamilyTypesFromServer));
		}

		if (!failures.isEmpty()) {
			throw error(String.format(
					"%d scope(s) supported in the well-known do not have their corresponding API family type registered in the Authorisation Server: %s",
					failures.size(), String.join(", ", failures)),
				args("scopes_supported", supportedScopesFromServer,
					"API family types", distinctApiFamilyTypesFromServer,
					"scopes_affected", failures));
		}

		logSuccess("All scopes supported from the well-known have their corresponding API family types registered",
			args("scopes_supported", supportedScopesFromServer,
				"API family types", distinctApiFamilyTypesFromServer));

		return env;
	}
}