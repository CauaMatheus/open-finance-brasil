package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class ExtractPortabilityId extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = "portability_id")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			if (!body.has("data") || !body.getAsJsonObject("data").has("portabilityId")) {
				throw error("Missing 'data.portabilityId' field in response body", args("body", body));
			}

			String portabilityId = OIDFJSON.getString(body.getAsJsonObject("data").get("portabilityId"));
			env.putString("portability_id", portabilityId);

			logSuccess("Extracted portabilityId", args("portability_id", portabilityId));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
