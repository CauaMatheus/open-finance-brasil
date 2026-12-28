package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;

import java.text.ParseException;
import java.util.Objects;

public abstract class AbstractEnsureOnlyXFieldWasUpdated extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String SAVED_ENV_KEY = "saved_" + RESPONSE_ENV_KEY;

	@Override
	@PreEnvironment(required = {RESPONSE_ENV_KEY, SAVED_ENV_KEY})
	public Environment evaluate(Environment env) {
		JsonObject response = extractResponseFromEnv(env, RESPONSE_ENV_KEY);
		JsonObject data = response.getAsJsonObject("data");

		JsonObject previousResponse = extractResponseFromEnv(env, SAVED_ENV_KEY);
		JsonObject previousData = previousResponse.getAsJsonObject("data");

		String previousValue = extractFieldValue(previousData);
		String newValue = extractFieldValue(data);

		if (Objects.equals(previousValue, newValue)) {
			throw error("The new value for this field must differ from the original value.",
				args("field name", getAllowedFieldDescription(),
					"previous", previousValue,
					"current", newValue));
		}

		JsonObject previousDataNoExempt = previousData.deepCopy();
		JsonObject newDataNoExempt = data.deepCopy();

		removeExemptFields(previousDataNoExempt);
		removeExemptFields(newDataNoExempt);

		if (!previousDataNoExempt.equals(newDataNoExempt)) {
			throw error("Unexpected fields were updated. Only one field, time fields and status may differ.",
				args("field name", getAllowedFieldDescription(),
					"previous", previousDataNoExempt,
					"current", newDataNoExempt));
		}

		logSuccess("Only one field has been updated, as expected",
			args("field name", getAllowedFieldDescription(),
				"previousValue", previousValue,
				"currentValue", newValue));

		return env;
	}

	protected void removeExemptFields(JsonObject obj) {
		obj.remove("status");
		obj.remove("statusUpdateDateTime");
		obj.remove("authorisedAtDateTime");
		obj.remove("updatedAtDateTime");
		obj.remove("expirationDateTime");
		obj.remove("riskSignals");

		removeAllowedField(obj);
	}

	private JsonObject extractResponseFromEnv(Environment env, String envKey) {
		try {
			return BodyExtractor.bodyFrom(env, envKey)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	protected abstract void removeAllowedField(JsonObject obj);

	protected abstract String extractFieldValue(JsonObject obj);

	protected abstract String getAllowedFieldDescription();
}
