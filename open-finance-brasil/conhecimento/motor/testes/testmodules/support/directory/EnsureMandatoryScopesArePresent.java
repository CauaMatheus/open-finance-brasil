package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EnsureMandatoryScopesArePresent extends AbstractScopesAndApiFamilyTypesCondition {

	private static final String DADOS_ROLE = "DADOS";

	@Override
	@PreEnvironment(required = {"server", GetOrganisationDomainRolesFromDirectory.ORGANISATION_ROLES})
	public Environment evaluate(Environment env) {
		List<String> supportedScopesFromServer = getSupportedScopes(env);
		List<String> roles = getOrganisationRoles(env);

		if (!roles.contains(DADOS_ROLE)) {
			logSuccess("Organisation does not hold the DADOS role, the mandatory scopes are not validated",
				args("roles", roles));
			return env;
		}

		List<String> missingMandatoryScopes = ScopeToApiFamilyTypeMap.MANDATORY_SCOPES.stream()
			.filter(scope -> !supportedScopesFromServer.contains(scope))
			.collect(Collectors.toList());

		if (!missingMandatoryScopes.isEmpty()) {
			throw error(String.format(
					"The organisation holds the DADOS role but the Authorisation Server is missing the mandatory scopes: %s",
					String.join(", ", missingMandatoryScopes)),
				args("scopes", supportedScopesFromServer,
					"mandatory_scopes", ScopeToApiFamilyTypeMap.MANDATORY_SCOPES,
					"missing_mandatory_scopes", missingMandatoryScopes));
		}

		logSuccess("All the mandatory scopes are declared in the well-known",
			args("scopes", supportedScopesFromServer,
				"mandatory_scopes", ScopeToApiFamilyTypeMap.MANDATORY_SCOPES));

		return env;
	}

	private List<String> getOrganisationRoles(Environment env) {
		JsonElement rolesElement = Optional.ofNullable(
			env.getElementFromObject(GetOrganisationDomainRolesFromDirectory.ORGANISATION_ROLES, "Roles")
		).orElseThrow(() -> error("Organisation Domain ROLEs not found in the environment"));

		JsonArray rolesArray = rolesElement.getAsJsonArray();
		List<String> roles = new ArrayList<>();
		for (JsonElement role : rolesArray) {
			roles.add(OIDFJSON.getString(role));
		}
		return roles;
	}
}