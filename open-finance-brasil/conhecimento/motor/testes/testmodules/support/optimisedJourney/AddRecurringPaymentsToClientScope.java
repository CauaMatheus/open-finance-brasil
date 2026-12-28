package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class AddRecurringPaymentsToClientScope extends AbstractCondition {

	@Override
	@PreEnvironment(required = "client")
	public Environment evaluate(Environment env) {
		JsonObject client = env.getObject("client");

		JsonElement scopeElement = client.get("scope");
		if (scopeElement == null) {
			throw error("scope missing in client object");
		}

		String scope = OIDFJSON.getString(scopeElement);
		if (Strings.isNullOrEmpty(scope)) {
			throw error("scope empty in client object");
		}

		if (scope.contains("recurring-consent")) {
			scope += " recurring-payments";
		}
		else {
			scope += " payments";
		}

		client.addProperty("scope", scope);

		logSuccess("Added scope of '"+scope+"' to client's scope", client);

		return env;
	}
}
