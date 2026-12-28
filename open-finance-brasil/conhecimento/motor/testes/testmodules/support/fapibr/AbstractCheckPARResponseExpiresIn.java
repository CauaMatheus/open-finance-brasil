package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.testmodule.Environment;


public abstract class AbstractCheckPARResponseExpiresIn extends AbstractCondition {

	@PreEnvironment(required = CallPAREndpoint.RESPONSE_KEY)
	protected long getDeclaredExpiresIn(Environment env) {
		Long expiresIn = env.getLong(CallPAREndpoint.RESPONSE_KEY, "body_json.expires_in");
		if (expiresIn == null) {
			throw error("expires_in is missing or empty in the pushed authorization response");
		}
		return expiresIn;
	}
}
