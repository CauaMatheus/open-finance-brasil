package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.math.BigDecimal;
import java.text.ParseException;

public class EnsureAvailableAmountDecreasedByOne extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full", strings = "available_amount")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			JsonObject data = body.getAsJsonObject("data");
			if (data == null || !data.has("availableAmount")) {
				throw error("Missing 'availableAmount' in data", args("body", body));
			}

			String availableAmountStr = OIDFJSON.getString(data.getAsJsonObject("availableAmount").get("amount"));
			String originalAmountStr = env.getString("available_amount");

			BigDecimal availableAmount = new BigDecimal(availableAmountStr);
			BigDecimal originalAmount = new BigDecimal(originalAmountStr);

			if (availableAmount.compareTo(originalAmount) == 0) {
				env.putBoolean("available_amount_update_check", false);
				logSuccess("Available Amount has not been updated yet",
					args("original available amount", originalAmountStr,
					"current available amount",availableAmountStr));
			}
			else if (availableAmount.compareTo(originalAmount.subtract(BigDecimal.ONE)) == 0) {
				env.putBoolean("available_amount_update_check", true);
				logSuccess("Available Amount has decreased by 1.00",
						args("original available amount", originalAmountStr,
							"current available amount",availableAmountStr));
				}
			else {
				throw error("The available amount was updated with an unexpected value.",
					args("original available amount", originalAmountStr,
						"current available amount",availableAmountStr));
			}
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
