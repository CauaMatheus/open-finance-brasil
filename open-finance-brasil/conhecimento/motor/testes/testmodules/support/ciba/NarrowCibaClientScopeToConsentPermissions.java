package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Keeps in the client scope only what the created consent's permissions cover (CIBA RP guide 4.3.3). */
public class NarrowCibaClientScopeToConsentPermissions extends AbstractCondition {

	private static final Set<String> JOURNEY_SCOPES = Set.of(
		OPFScopesEnum.OPEN_ID.getScope(), OPFScopesEnum.CONSENTS.getScope(), OPFScopesEnum.RESOURCES.getScope());

	/** Product permissions are named after their scope, e.g. LOANS_READ and INVOICE_FINANCINGS_READ. */
	private static boolean isCovered(String scope, Set<String> permissions) {
		if (JOURNEY_SCOPES.contains(scope)) {
			return true;
		}
		String prefix = scope.toUpperCase(Locale.ROOT).replace('-', '_') + "_";
		return permissions.stream().anyMatch(permission -> permission.startsWith(prefix));
	}

	@Override
	@PreEnvironment(required = {"client", "consent_endpoint_response"})
	@PostEnvironment(required = "client")
	public Environment evaluate(Environment env) {
		Set<String> permissions = new LinkedHashSet<>();
		getJsonArrayFromEnvironment(env, "consent_endpoint_response", "data.permissions",
			"data.permissions in the consent response").forEach(permission -> permissions.add(OIDFJSON.getString(permission)));

		String original = getStringFromEnvironment(env, "client", "scope", "scope in client object");
		if (original.isBlank()) {
			throw error("scope in client object is blank");
		}
		Map<Boolean, List<String>> covered = Arrays.stream(original.trim().split("\\s+"))
			.collect(Collectors.partitioningBy(scope -> isCovered(scope, permissions)));
		String scope = String.join(" ", covered.get(true));

		env.getObject("client").addProperty("scope", scope);

		logSuccess("Kept in the client scope only the scopes the consent permissions cover",
			args("scope", scope, "removed", covered.get(false), "consent_permissions", permissions));

		return env;
	}
}
