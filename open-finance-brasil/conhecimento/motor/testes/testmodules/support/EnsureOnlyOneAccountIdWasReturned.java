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

public class EnsureOnlyOneAccountIdWasReturned extends AbstractCondition {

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

		JsonArray dataArray = findDataArray(body);
		long accountIdCount = 0;
		for (JsonElement element : dataArray) {
			if (element.isJsonObject() && element.getAsJsonObject().has("accountId")) {
				accountIdCount++;
			}
		}

		if (accountIdCount == 0) {
			throw error("No records with accountId found in response", Map.of("dataArraySize", dataArray.size()));
		}

		if (accountIdCount > 1) {
			throw error("More than one record with accountId found in response", Map.of("accountIdCount", accountIdCount));
		}

		logSuccess("Exactly one record with accountId found", Map.of("accountIdCount", accountIdCount));
		return env;
	}

	private JsonArray findDataArray(JsonObject body) {
		if (body.has("data") && body.get("data").isJsonArray()) {
			return body.getAsJsonArray("data");
		}
		throw error("Could not find data array in response", Map.of("body_keys", body.keySet().toString()));
	}
}
