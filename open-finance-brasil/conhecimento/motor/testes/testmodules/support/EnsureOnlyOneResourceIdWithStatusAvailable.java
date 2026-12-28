package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Map;

public class EnsureOnlyOneResourceIdWithStatusAvailable extends AbstractCondition {

	private static final String AVAILABLE = "AVAILABLE";

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		JsonObject body;
		try {
			body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}

		if (!body.has("data") || !body.get("data").isJsonArray()) {
			throw error("Could not find data array in response", Map.of("body_keys", body.keySet().toString()));
		}
		JsonArray dataArray = body.getAsJsonArray("data");

		long availableCount = 0;
		for (JsonElement element : dataArray) {
			if (!element.isJsonObject()) {
				continue;
			}
			JsonElement statusEl = element.getAsJsonObject().get("status");
			if (statusEl != null && AVAILABLE.equals(OIDFJSON.getString(statusEl))) {
				availableCount++;
			}
		}

		if (availableCount == 0) {
			throw error("No resources with status AVAILABLE were returned",
				Map.of("totalCount", dataArray.size()));
		}

		if (availableCount > 1) {
			throw error("More than one resource with status AVAILABLE was returned",
				Map.of("availableCount", availableCount, "totalCount", dataArray.size()));
		}

		logSuccess("Exactly one resource with status AVAILABLE found",
			Map.of("availableCount", availableCount, "totalCount", dataArray.size()));
		return env;
	}
}
