package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.jsonAsserting.AbstractJsonAssertingCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class CheckConsentsPaymentsPollMoreThanOneSchd extends AbstractJsonAssertingCondition {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String STOP_POLLING_FLAG = "payment_proxy_check_for_reject";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		Integer responseCode = env.getInteger(RESPONSE_ENV_KEY, "status");
		if (responseCode == null || responseCode != 200) {
			env.putBoolean(STOP_POLLING_FLAG, true);
			logSuccess("Response status is not 200; stop polling", args("status", responseCode));
			return env;
		}

		JsonElement body = bodyFrom(env, RESPONSE_ENV_KEY);
		JsonElement dataElement = findByPath(body, "data");
		if (!dataElement.isJsonArray()) {
			throw error("data is not JSON array", args("data", dataElement));
		}

		JsonArray data = dataElement.getAsJsonArray();
		int schdCount = 0;
		for (JsonElement paymentElement : data) {
			String status = OIDFJSON.getString(findByPath(paymentElement, "status"));
			if ("SCHD".equals(status)) {
				schdCount++;
			}
		}

		if (schdCount > 1) {
			env.putBoolean(STOP_POLLING_FLAG, false);
			logSuccess("More than one payment is still SCHD; continue polling", args("schd_count", schdCount));
		} else {
			env.putBoolean(STOP_POLLING_FLAG, true);
			logSuccess("At most one payment is SCHD; stop polling", args("schd_count", schdCount));
		}
		return env;
	}
}