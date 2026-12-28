package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class OverrideScopeWithOpenIdCreditPortabilityLoansResources extends AbstractCondition {
	@Override
	public Environment evaluate(Environment env) {
		JsonObject client = (JsonObject) env.getElementFromObject("config", "client");
		client.addProperty("scope", "openid credit-portability loans resources");
		logSuccess("Scope added to client", args("client", client));
		return env;
	}
}