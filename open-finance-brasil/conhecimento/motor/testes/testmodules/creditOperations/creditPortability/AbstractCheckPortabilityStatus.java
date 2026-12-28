package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.testmodule.Environment;

import java.util.List;

public abstract class AbstractCheckPortabilityStatus extends AbstractEnsureContractStatusWas {

	@Override
	public Environment evaluate(Environment env) {

		boolean isStatusAsExpected = checkContractStatus(env);
		String status = getStatus();
		List<String> expectedStatuses = getExpectedStatuses();

		if (isStatusAsExpected) {
			env.putBoolean("portability_status_check_for_reject", false);
			logSuccess("Status still in the expected state", args("State", status, "Expected", expectedStatuses));
		} else {
			env.putBoolean("portability_status_check_for_reject", true);
			logSuccess("Status no longer in the expected state", args("State", status, "Expected", expectedStatuses));
		}
		return env;
	}
}
