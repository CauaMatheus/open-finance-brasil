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
import java.util.Optional;

public class ExtractAccountIds extends AbstractCondition {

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
			throw error("Could not parse body", e);
		}

		JsonArray data = Optional.ofNullable(body.get("data"))
			.orElse(new JsonArray())
			.getAsJsonArray();

		JsonArray accountIds = new JsonArray();
		for(JsonElement e : data){
			accountIds.add(OIDFJSON.getString(e.getAsJsonObject().get("creditCardAccountId")));
		}

		JsonObject wrapper = new JsonObject();
		wrapper.add("accountIds", accountIds);
		env.putObject("accountIds", wrapper);

		logSuccess("Extracted ".concat(String.valueOf(data.size()).concat(" accountIds")));

		return env;

	}
}
