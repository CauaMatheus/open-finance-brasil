package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Map;
import java.util.Optional;

public class EnsureConsentResponsePaymentAmountMatchesRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"consent_endpoint_response_full", "resource"})
	public Environment evaluate(Environment env) {
		String requestAmount = Optional.ofNullable(env.getString("resource", "brazilPaymentConsent.data.payment.amount"))
			.orElseThrow(() -> error("Could not find payment amount in consent request"));

		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "consent_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from consent response"))
			);

			String responseAmount = Optional.ofNullable(body.getAsJsonObject("data"))
				.map(data -> data.getAsJsonObject("payment"))
				.map(payment -> payment.get("amount"))
				.map(OIDFJSON::getString)
				.orElseThrow(() -> error("Could not find data.payment.amount in consent response", args("body", body)));

			if (!requestAmount.equals(responseAmount)) {
				throw error("Consent response payment.amount does not match the request amount",
					Map.of("request_amount", requestAmount, "response_amount", responseAmount));
			}

			logSuccess("Consent response payment.amount matches request amount",
				Map.of("amount", responseAmount));

		} catch (ParseException e) {
			throw error("Could not parse consent response body", e);
		}

		return env;
	}
}
