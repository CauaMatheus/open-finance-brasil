package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class OverrideScopeWithCreditPortabilityScopes extends AbstractCondition {
	@Override
	public Environment evaluate(Environment env) {
		JsonObject client = (JsonObject) env.getElementFromObject("config", "client");
		client.addProperty("scope", "openid consents credit-portability loans financings unarranged-accounts-overdraft invoice-financings resources");
		logSuccess("Scope added to client", args("client", client));
		return env;
	}
}