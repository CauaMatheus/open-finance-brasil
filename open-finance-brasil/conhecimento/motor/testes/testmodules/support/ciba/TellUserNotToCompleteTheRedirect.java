package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class TellUserNotToCompleteTheRedirect extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		log("The authorization URL below starts the journey as a traditional redirect. Do NOT complete it - "
			+ "this scenario proves the consent can still be authorised over CIBA after the redirect attempt is "
			+ "abandoned. The test will wait for the authorization request to expire and then continue over the "
			+ "backchannel, where you will be asked to approve the consent on your device.");

		return env;
	}
}
