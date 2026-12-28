package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Map;

public class ExtractHasReservedBalanceFlag extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = "hasReservedBalance")
	public Environment evaluate(Environment env) {

		JsonObject body;
		try {
			body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
		} catch (ParseException e) {
			throw error("Could not parse body");
		}

		JsonElement dataElem = body.get("data");
		if (dataElem == null || !dataElem.isJsonObject()) {
			throw error("Data object not found in response body.", args("body", body));
		}

		JsonObject data = dataElem.getAsJsonObject();
		JsonElement hasReservedBalanceElem = data.get("hasReservedBalance");

		if (hasReservedBalanceElem == null || hasReservedBalanceElem.isJsonNull()) {
			env.putString("hasReservedBalance", "absent");
			logSuccess("hasReservedBalance field is not present in response", Map.of("data", data));
			return env;
		}

		boolean hasReservedBalance = OIDFJSON.getBoolean(hasReservedBalanceElem);
		env.putString("hasReservedBalance", String.valueOf(hasReservedBalance));
		logSuccess("Extracted hasReservedBalance flag", Map.of("hasReservedBalance", hasReservedBalance));
		return env;
	}
}
