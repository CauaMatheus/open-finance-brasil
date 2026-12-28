package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureCreditPortabilityCpfIsPresent extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonElement creditPortabilityElement = env.getElementFromObject("config", "conditionalResources.brazilCpfCreditPortability");

		if (creditPortabilityElement == null) {
			env.putBoolean("continue_test", false);
			throw error("Logged user CPF - Credit Portability Test field is empty. Institution is assumed to not have this functionality and the test will be skipped.");
		}

		logSuccess("Logged user CPF - Credit Portability Test field is filled. The test will continue its execution",
			args("Logged user CPF", OIDFJSON.getString(creditPortabilityElement)));
		return env;
	}
}
