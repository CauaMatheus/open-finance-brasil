package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.FAPIBrazilValidateIdTokenACRClaim;
import net.openid.conformance.testmodule.Environment;

/**
 * The parent's check needs nothing but the id_token, yet it declares authorization_endpoint_request as required, which
 * only the redirect fallback modules create. The CIBA grant has no authorization request, so only the id_token is
 * required here.
 */
public class EnsureCibaIdTokenAcrClaimIsPermitted extends FAPIBrazilValidateIdTokenACRClaim {

	@Override
	@PreEnvironment(required = "id_token")
	public Environment evaluate(Environment env) {
		return super.evaluate(env);
	}
}
