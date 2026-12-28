package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums.InstalmentPeriodicityEnumV2;
import net.openid.conformance.testmodule.Environment;

public class PreparePortabilityRequestWithDifferentInstalmentPeriodicityV1n1 extends AbstractPreparePortabilityRequest {

	@Override
	protected String getInstalmentPeriodicity(Environment env) {
		String instalmentPeriodicityOriginalValue = env.getString("instalment_periodicity");
		if (instalmentPeriodicityOriginalValue.equals(InstalmentPeriodicityEnumV2.ANUAL.toString())) {
			return InstalmentPeriodicityEnumV2.MENSAL.toString();
		} else {
			return InstalmentPeriodicityEnumV2.ANUAL.toString();
		}
	}
}
