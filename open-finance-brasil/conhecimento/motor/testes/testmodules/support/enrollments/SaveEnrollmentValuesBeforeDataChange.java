package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class SaveEnrollmentValuesBeforeDataChange extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject body = extractBodyFromEnv(env);
		JsonObject data = body.getAsJsonObject("data");

		if (data == null) {
			throw error("Could not extract data from response body", args("response body", body));
		}

		// Save transactionLimit if present
		if (data.has("transactionLimit")) {
			String transactionLimit = OIDFJSON.getString(data.get("transactionLimit"));
			env.putString("original_transaction_limit", transactionLimit);
			logSuccess("Saved original transactionLimit", args("transactionLimit", transactionLimit));
		}

		// Save dailyLimit if present
		if (data.has("dailyLimit")) {
			String dailyLimit = OIDFJSON.getString(data.get("dailyLimit"));
			env.putString("original_daily_limit", dailyLimit);
			logSuccess("Saved original dailyLimit", args("dailyLimit", dailyLimit));
		}

		// Save expirationDateTime if present
		if (data.has("expirationDateTime")) {
			String expirationDateTime = OIDFJSON.getString(data.get("expirationDateTime"));
			env.putString("original_expiration_date_time", expirationDateTime);
			logSuccess("Saved original expirationDateTime", args("expirationDateTime", expirationDateTime));
		}

		return env;
	}

	private JsonObject extractBodyFromEnv(Environment env) {
		try {
			return BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse body");
		}
	}
}
