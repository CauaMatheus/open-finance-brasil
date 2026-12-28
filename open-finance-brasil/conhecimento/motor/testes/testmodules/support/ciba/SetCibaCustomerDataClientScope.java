package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.ScopesEnum;
import net.openid.conformance.testmodule.Environment;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SetCibaCustomerDataClientScope extends AbstractCondition {

	public static final String CLIENT_SCOPE_CONFIG_FIELD = "client.scope";

	private static final List<OPFScopesEnum> JOURNEY_REQUIRED_SCOPES = List.of(
		OPFScopesEnum.OPEN_ID,
		OPFScopesEnum.CONSENTS,
		OPFScopesEnum.RESOURCES);

	public static List<String> customerDataScopes() {
		Set<String> scopes = new LinkedHashSet<>();
		JOURNEY_REQUIRED_SCOPES.forEach(scope -> scopes.add(scope.getScope()));
		Stream.of(OPFCategoryEnum.ALL_PERSONAL_PHASE2, OPFCategoryEnum.ALL_BUSINESS_PHASE2, OPFCategoryEnum.ALL_PHASE4)
			.flatMap(category -> category.getScopes().stream())
			.map(ScopesEnum::getScope)
			.sorted()
			.forEach(scopes::add);
		return List.copyOf(scopes);
	}

	@Override
	@PreEnvironment(required = {"config", "original_client_config", "dynamic_registration_endpoint_response"})
	@PostEnvironment(required = {"config", "original_client_config"})
	public Environment evaluate(Environment env) {
		String granted = getStringFromEnvironment(env, "dynamic_registration_endpoint_response",
			"body_json.scope", "scope in dynamic registration response");
		Set<String> grantedScopes = Set.copyOf(Arrays.asList(granted.trim().split("\\s+")));

		List<String> missing = JOURNEY_REQUIRED_SCOPES.stream()
			.map(OPFScopesEnum::getScope)
			.filter(scope -> !grantedScopes.contains(scope))
			.toList();
		if (!missing.isEmpty()) {
			throw error("The scope granted at dynamic client registration is missing scopes the CIBA Customer "
					+ "Data journey cannot run without",
				args("granted", granted, "missing", missing));
		}

		String scope = customerDataScopes().stream()
			.filter(grantedScopes::contains)
			.collect(Collectors.joining(" "));

		env.putString("original_client_config", "scope", scope);
		env.putString("config", CLIENT_SCOPE_CONFIG_FIELD, scope);

		logSuccess("Set the client scope for the CIBA Customer Data journey to the customer data scopes the "
			+ "authorisation server granted", args("scope", scope, "granted", granted));

		return env;
	}
}
