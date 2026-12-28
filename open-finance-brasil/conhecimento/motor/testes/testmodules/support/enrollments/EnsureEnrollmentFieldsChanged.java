package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Objects;

public class EnsureEnrollmentFieldsChanged extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject body = extractBodyFromEnv(env);
		JsonObject data = body.getAsJsonObject("data");

		if (data == null) {
			throw error("Could not extract data from response body", args("response body", body));
		}

		boolean hasChanges = false;

		hasChanges |= ensureFieldHasChanged(
			env.getString("original_transaction_limit"), "transactionLimit", data);

		hasChanges |= ensureFieldHasChanged(
			env.getString("original_daily_limit"), "dailyLimit", data);

		hasChanges |= ensureFieldHasChanged(
			env.getString("original_expiration_date_time"), "expirationDateTime", data);

		if (!hasChanges) {
			throw error("None of the enrollment fields (transactionLimit, dailyLimit, expirationDateTime) have changed from their original values");
		}

		logSuccess("At least one enrollment field has changed from its original value");
		return env;
	}

	private boolean ensureFieldHasChanged(
		String originalValue, String fieldName, JsonObject data) {

		String currentValue = data.has(fieldName) ?
			OIDFJSON.getString(data.get(fieldName)) : null;

		if (Objects.equals(currentValue, originalValue)) {
			return false;
		}

		logSuccess(fieldName + " has changed",
			args("original", originalValue, "currentValue", currentValue));

		return true;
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
