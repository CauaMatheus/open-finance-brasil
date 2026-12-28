package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class CardAccountSelector extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			JsonArray dataArray = Optional.ofNullable(body.get("data")).orElse(new JsonArray()).getAsJsonArray();
			if (dataArray.isEmpty()) {
				throw error("Data field is empty, no further processing required");
			}


			String creditCardAccountId = Optional.ofNullable(dataArray.get(0).getAsJsonObject().get("creditCardAccountId"))
				.map(OIDFJSON::getString)
				.orElseThrow(() -> error("Could not find creditCardAccountId"));

			env.putString("accountId", creditCardAccountId);
			return env;
		} catch (ParseException e) {
			throw error("Could not parse body");
		}
	}
}
