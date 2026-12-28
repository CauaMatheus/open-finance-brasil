package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums.InstalmentPeriodicityEnumV2;
import net.openid.conformance.testmodule.Environment;

public class CheckContractInstalmentPeriodicityIsSupportedByPortability extends AbstractCondition {

	@Override
	@PreEnvironment(strings = "instalment_periodicity")
	public Environment evaluate(Environment env) {
		String instalmentPeriodicity = env.getString("instalment_periodicity");
		boolean supported = InstalmentPeriodicityEnumV2.toSet().contains(instalmentPeriodicity);
		env.putBoolean("instalment_periodicity_supported", supported);

		if (supported) {
			logSuccess("The Loans instalmentPeriodicity is supported by the Credit Portability proposedContract",
				args("instalmentPeriodicity", instalmentPeriodicity, "supported", supported));
		} else {
			log("The Loans instalmentPeriodicity is not supported by the Credit Portability proposedContract",
				args("instalmentPeriodicity", instalmentPeriodicity, "supported", supported));
		}

		return env;
	}
}
