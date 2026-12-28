package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.jsonAsserting.AbstractJsonAssertingCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureAllPaymentsAreScheduled extends AbstractJsonAssertingCondition {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonElement body = bodyFrom(env, RESPONSE_ENV_KEY);
		JsonElement dataElement = findByPath(body, "data");
		if (!dataElement.isJsonArray()) {
			throw error("data is not JSON array", args("data", dataElement));
		}

		JsonArray data = dataElement.getAsJsonArray();
		for (JsonElement paymentElement : data) {
			String status = OIDFJSON.getString(findByPath(paymentElement, "status"));
			if (!"SCHD".equals(status)) {
				throw error("Payment is not scheduled", args("payment", paymentElement));
			}
		}

		logSuccess("All payments are scheduled");

		return env;
	}
}
