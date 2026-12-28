package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AddConsentsOrPaymentsScopeToClientConfig extends AbstractCondition {
	private static final List<String> SCOPES_IN_PREFERENCE_ORDER = List.of("consents", "payments");

	@Override
	@PreEnvironment(required = {"server", "config"})
	public Environment evaluate(Environment env) {
		String configuredScope = env.getString("config", "client.scope");
		if (configuredScope != null && Arrays.stream(configuredScope.split(" ")).anyMatch(SCOPES_IN_PREFERENCE_ORDER::contains)) {
			logSuccess("Using the scope from the client configuration", args("scope", configuredScope));
			return env;
		}

		JsonElement scopesSupportedElement = env.getElementFromObject("server", "scopes_supported");
		if (scopesSupportedElement == null || !scopesSupportedElement.isJsonArray()) {
			throw error("scopes_supported is missing from the server discovery document or is not an array");
		}

		Set<String> scopesSupported = new HashSet<>();
		for (JsonElement scope : scopesSupportedElement.getAsJsonArray()) {
			if (!scope.isJsonPrimitive() || !scope.getAsJsonPrimitive().isString()) {
				throw error("scopes_supported in the server discovery document contains a value that is not a string", args("scopes_supported", scopesSupportedElement));
			}
			scopesSupported.add(OIDFJSON.getString(scope));
		}

		String scope = SCOPES_IN_PREFERENCE_ORDER.stream()
			.filter(scopesSupported::contains)
			.findFirst()
			.orElseThrow(() -> error("Server supports neither the consents nor the payments scope", args("scopes_supported", scopesSupportedElement)));

		env.putString("config", "client.scope", scope);
		logSuccess("Scope was added to the client config from the server discovery document", args("scope", scope));

		return env;
	}
}
