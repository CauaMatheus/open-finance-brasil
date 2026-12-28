package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureRecurringConsentFieldsAreAsInPatchRequestOnlyCreditorName extends EnsureRecurringConsentFieldsAreAsInPatchRequest {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject response = extractResponseFromEnv(env);
		JsonObject data = response.getAsJsonObject("data");

		validateField(env, "consent_edition_amount", data, "$.recurringConfiguration.automatic.maximumVariableAmount", "maximumVariableAmount");

		logSuccess("All fields have been updated as expected after consent edition");

		return env;
	}
}
