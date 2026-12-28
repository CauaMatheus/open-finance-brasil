package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class SaveFirstPortabilityResponseIdentity extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = {"first_portability_id", "first_creation_date_time"})
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			if (!body.has("data") || !body.getAsJsonObject("data").has("portabilityId")) {
				throw error("Missing 'data.portabilityId' field in response body", args("body", body));
			}

			if (!body.getAsJsonObject("data").has("creationDateTime")) {
				throw error("Missing 'data.creationDateTime' field in response body", args("body", body));
			}

			String portabilityId = OIDFJSON.getString(body.getAsJsonObject("data").get("portabilityId"));
			String creationDateTime = OIDFJSON.getString(body.getAsJsonObject("data").get("creationDateTime"));
			env.putString("first_portability_id", portabilityId);
			env.putString("first_creation_date_time", creationDateTime);

			logSuccess("Saved first portability response identity", args("first_portability_id", portabilityId, "first_creation_date_time", creationDateTime));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
