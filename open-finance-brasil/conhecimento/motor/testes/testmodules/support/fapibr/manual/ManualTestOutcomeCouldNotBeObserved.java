package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class ManualTestOutcomeCouldNotBeObserved extends AbstractCondition {

	public static final String OBSERVATION_KEY = "manual_observation_gap";

	@Override
	public Environment evaluate(Environment env) {
		throw error(env.getString(OBSERVATION_KEY));
	}

}
