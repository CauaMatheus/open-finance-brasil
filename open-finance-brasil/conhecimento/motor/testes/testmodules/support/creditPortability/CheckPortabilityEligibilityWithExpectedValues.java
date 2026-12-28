package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityEligibilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;


public class CheckPortabilityEligibilityWithExpectedValues extends AbstractCondition {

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

			if (!portability.has("isEligible")) {
				throw error("Missing 'isEligible' in portability", args("portability", portability));
			}

			boolean actualIsEligible = OIDFJSON.getBoolean(portability.get("isEligible"));

			String expectedStatus = env.getString("expected_portability_status");
			if (!ContractCreditPortabilityEligibilityStatusEnum.toSet().contains(expectedStatus)) {
				throw error("Invalid expected_portability_status", args("value", expectedStatus));
			}

			// validate the status only if isEligible is true, otherwise the field is not required
			boolean statusMatches = true;
			String actualStatus = null;
			if (actualIsEligible) {
				if (!portability.has("status")) {
					throw error("Missing 'status' in portability when isEligible is true", args("portability", portability));
				}
				actualStatus = OIDFJSON.getString(portability.get("status"));
				statusMatches = expectedStatus.equalsIgnoreCase(actualStatus);
			}

			boolean expectedIsEligible = env.getBoolean("expected_portability_isEligible");
			boolean eligibilityMatches = expectedIsEligible == actualIsEligible;
			boolean result = statusMatches && eligibilityMatches;

			env.putBoolean("portability_eligibility_check", result);

			if (result) {
				logSuccess("Portability eligibility matched expected values", args(
					"actual_status", actualStatus,
					"actual_isEligible", actualIsEligible,
					"expected_status", expectedStatus,
					"expected_isEligible", expectedIsEligible
				));
			} else {
				log("Portability eligibility did not match expected values", args(
					"actual_status", actualStatus,
					"actual_isEligible", actualIsEligible,
					"expected_status", expectedStatus,
					"expected_isEligible", expectedIsEligible
				));
			}

			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
