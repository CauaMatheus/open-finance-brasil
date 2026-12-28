package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class BeforeExpiryOpeningReturnedWithoutError extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		throw error("The before-expiry opening returned to the client redirect URI without an error, " +
			"which means the tester authenticated and authorised the consent instead of staying parked on the authorization screen as instructed, " +
			"so the request_uri was legitimately consumed and the expiry boundary can no longer be observed");
	}

}
