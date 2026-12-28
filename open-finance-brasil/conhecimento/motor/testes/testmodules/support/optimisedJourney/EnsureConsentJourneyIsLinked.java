package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class EnsureConsentJourneyIsLinked extends AbstractCondition {

	private static final String RESPONSE_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_KEY)
	public Environment evaluate(Environment env) {
		JsonObject data = extractData(env);
		JsonElement journey = data.get("journey");
		if (journey == null || !journey.isJsonObject()) {
			throw error("The consent was created with isLinked set to true, but the response has no data.journey object",
				args("data", data));
		}

		JsonElement isLinked = journey.getAsJsonObject().get("isLinked");
		if (!isBooleanTrue(isLinked)) {
			throw error("The consent was created with isLinked set to true, but data.journey.isLinked is not true",
				args("journey", journey));
		}

		logSuccess("The consent response carries data.journey.isLinked set to true", args("journey", journey));
		return env;
	}

	private JsonObject extractData(Environment env) {
		try {
			return BodyExtractor.bodyFrom(env, RESPONSE_KEY)
				.map(body -> body.getAsJsonObject().get("data"))
				.filter(JsonElement::isJsonObject)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("Could not extract the data object from the consent response"));
		} catch (ParseException e) {
			throw error("Could not parse the consent response body", e);
		}
	}

	private boolean isBooleanTrue(JsonElement element) {
		return element != null
			&& element.isJsonPrimitive()
			&& element.getAsJsonPrimitive().isBoolean()
			&& OIDFJSON.getBoolean(element);
	}
}
