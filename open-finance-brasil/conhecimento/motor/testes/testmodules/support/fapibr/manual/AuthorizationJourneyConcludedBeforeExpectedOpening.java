package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class AuthorizationJourneyConcludedBeforeExpectedOpening extends AbstractCondition {

	public static final String DETAIL_KEY = "authorization_journey_concluded_detail";

	@Override
	@PreEnvironment(strings = DETAIL_KEY)
	public Environment evaluate(Environment env) {
		throw error(env.getString(DETAIL_KEY));
	}

}
