package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class RemoveRecurringConsentScopeFromTokenEndpointRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = { "token_endpoint_request_form_parameters" })
	@PostEnvironment(required = "token_endpoint_request_form_parameters")
	public Environment evaluate(Environment env) {
		JsonObject tokenEndpointRequest = env.getObject("token_endpoint_request_form_parameters");

		String currentScope = tokenEndpointRequest.get("scope") != null ?
			OIDFJSON.getString(tokenEndpointRequest.get("scope")) : null;

		if (Strings.isNullOrEmpty(currentScope)) {
			log("No scope found in token endpoint request, nothing to modify");
			return env;
		}

		String modifiedScope = currentScope.replaceAll("\\brecurring-consent:[^\\s]+\\s*", "")
			.replaceAll("\\brecurring-consent\\s*", "")
			.replaceAll("\\s+", " ")
			.trim();

		tokenEndpointRequest.addProperty("scope", modifiedScope);

		env.putObject("token_endpoint_request_form_parameters", tokenEndpointRequest);

		logSuccess("Removed recurring-consent scope from token endpoint request",
			args("original_scope", currentScope, "modified_scope", modifiedScope));

		return env;
	}
}
