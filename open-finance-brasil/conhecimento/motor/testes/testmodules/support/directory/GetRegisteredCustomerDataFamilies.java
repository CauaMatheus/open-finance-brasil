package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.testmodule.Environment;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GetRegisteredCustomerDataFamilies extends AbstractScopesAndApiFamilyTypesCondition {

	public static final String ENV_KEY = "registered_customer_data_families";

	public static final Map<CibaProductType, String> CUSTOMER_DATA_FAMILIES = Map.of(
		CibaProductType.PERSONAL, "customers-personal",
		CibaProductType.BUSINESS, "customers-business"
	);

	@Override
	@PreEnvironment(required = "authorisation_server")
	@PostEnvironment(strings = ENV_KEY)
	public Environment evaluate(Environment env) {
		List<String> apiFamilyTypes = getDistinctApiFamilyTypes(env);

		EnumSet<CibaProductType> registered = EnumSet.noneOf(CibaProductType.class);
		for (CibaProductType type : CibaProductType.values()) {
			if (apiFamilyTypes.contains(CUSTOMER_DATA_FAMILIES.get(type))) {
				registered.add(type);
			}
		}

		env.putString(ENV_KEY, CibaProductType.format(registered));

		logSuccess("Read the customer data families the Authorisation Server registers",
			args("registered", families(registered),
				"not_registered", families(EnumSet.complementOf(registered))));

		return env;
	}

	public static String families(EnumSet<CibaProductType> types) {
		if (types.isEmpty()) {
			return "none";
		}
		return types.stream().map(CUSTOMER_DATA_FAMILIES::get).collect(Collectors.joining(" and "));
	}
}
