package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.testmodule.Environment;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class EnsureAccountFlagsMatchRegisteredCustomerDataFamilies extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {CibaProductType.DIRECTORY_ENV_KEY, GetRegisteredCustomerDataFamilies.ENV_KEY})
	public Environment evaluate(Environment env) {
		EnumSet<CibaProductType> declared = CibaProductType.parseSet(env.getString(CibaProductType.DIRECTORY_ENV_KEY));
		EnumSet<CibaProductType> registered = CibaProductType.parseSet(env.getString(GetRegisteredCustomerDataFamilies.ENV_KEY));

		List<String> failures = new ArrayList<>();
		for (CibaProductType type : CibaProductType.values()) {
			String family = GetRegisteredCustomerDataFamilies.CUSTOMER_DATA_FAMILIES.get(type);
			if (registered.contains(type) && !declared.contains(type)) {
				failures.add(String.format("%s is registered but '%s' is not declared", family, type.directoryFlag()));
			} else if (!registered.contains(type) && declared.contains(type)) {
				failures.add(String.format("'%s' is declared but %s is not registered", type.directoryFlag(), family));
			}
		}

		if (!failures.isEmpty()) {
			throw error(String.format(
					"The PF and PJ account flags declared in the Directory are not coherent with the customer data families the Authorisation Server registers: %s",
					String.join("; ", failures)),
				args("declared_in_directory", CibaProductType.flags(declared),
					"registered_customer_data_families", GetRegisteredCustomerDataFamilies.families(registered),
					"failures", failures));
		}

		logSuccess("The PF and PJ account flags declared in the Directory are coherent with the customer data families the Authorisation Server registers",
			args("declared_in_directory", CibaProductType.flags(declared),
				"registered_customer_data_families", GetRegisteredCustomerDataFamilies.families(registered)));

		return env;
	}
}
