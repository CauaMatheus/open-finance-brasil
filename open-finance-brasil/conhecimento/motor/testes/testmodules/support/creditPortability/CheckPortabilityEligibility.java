package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;


public class CheckPortabilityEligibility extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			JsonObject data = body.getAsJsonObject("data");
			if (data == null || !data.has("portability")) {
				throw error("Missing 'portability' object in data", args("body", body));
			}

			JsonObject portability = data.getAsJsonObject("portability");

			boolean actualIsEligible = OIDFJSON.getBoolean(portability.get("isEligible"));

			boolean expectedIsEligible = env.getBoolean("expected_portability_isEligible");

			boolean eligibilityMatches = expectedIsEligible == actualIsEligible;

			env.putBoolean("portability_eligibility_check", eligibilityMatches);

			if (eligibilityMatches) {
				logSuccess("Portability eligibility matched expected values", args(
					"actual_isEligible", actualIsEligible,
					"expected_isEligible", expectedIsEligible
				));
			} else {
				log("Portability eligibility did not match expected values", args(
					"actual_isEligible", actualIsEligible,
					"expected_isEligible", expectedIsEligible
				));
			}

			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
