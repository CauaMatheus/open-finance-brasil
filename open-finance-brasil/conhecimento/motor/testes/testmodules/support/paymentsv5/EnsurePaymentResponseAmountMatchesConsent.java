package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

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
import java.util.Optional;

public class EnsurePaymentResponseAmountMatchesConsent extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"resource_endpoint_response_full", "resource"})
	public Environment evaluate(Environment env) {
		String consentAmount = Optional.ofNullable(env.getString("resource", "brazilPaymentConsent.data.payment.amount"))
			.orElseThrow(() -> error("Could not find payment amount in consent"));

		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from payment response"))
			);

			JsonElement dataElement = Optional.ofNullable(body.get("data"))
				.orElseThrow(() -> error("Could not find data in payment response", args("body", body)));

			String responseAmount;
			if (dataElement.isJsonArray()) {
				JsonArray dataArray = dataElement.getAsJsonArray();
				if (dataArray.isEmpty()) {
					throw error("Payment response data array is empty");
				}
				responseAmount = extractAmountFromPaymentData(dataArray.get(0).getAsJsonObject());
			} else {
				responseAmount = extractAmountFromPaymentData(dataElement.getAsJsonObject());
			}

			if (!consentAmount.equals(responseAmount)) {
				throw error("Payment response amount does not match consent amount",
					Map.of("consent_amount", consentAmount, "response_amount", responseAmount));
			}

			logSuccess("Payment response amount matches consent amount",
				Map.of("amount", responseAmount));

		} catch (ParseException e) {
			throw error("Could not parse payment response body", e);
		}

		return env;
	}

	private String extractAmountFromPaymentData(JsonObject data) {
		return Optional.ofNullable(data.getAsJsonObject("payment"))
			.map(payment -> payment.get("amount"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Could not find payment.amount in payment response data", args("data", data)));
	}
}
