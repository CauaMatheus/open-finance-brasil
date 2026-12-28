package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class EnsurePortabilityIdempotentResponseMatchesFirst extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full", strings = {"first_portability_id", "first_creation_date_time"})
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

			String expectedPortabilityId = env.getString("first_portability_id");
			String expectedCreationDateTime = env.getString("first_creation_date_time");

			if (!expectedPortabilityId.equals(portabilityId) || !expectedCreationDateTime.equals(creationDateTime)) {
				throw error("Idempotent resend (same x-idempotency-key and payload) must return the original portability, but the response differs",
					args(
						"expected_portability_id", expectedPortabilityId,
						"actual_portability_id", portabilityId,
						"expected_creation_date_time", expectedCreationDateTime,
						"actual_creation_date_time", creationDateTime
					));
			}

			logSuccess("Idempotent resend returned the original portability", args("portability_id", portabilityId, "creation_date_time", creationDateTime));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
