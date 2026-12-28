package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class EnsureLoanContractInterestRatesContainsNominalAndEfetivaAA extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			if (!body.has("data") || !body.getAsJsonObject("data").has("interestRates")) {
				throw error("Missing 'data.interestRates' field in response body", args("body", body));
			}

			JsonArray interestRates = body.getAsJsonObject("data").getAsJsonArray("interestRates");

			boolean hasNominalAA = false;
			boolean hasEfetivaAA = false;

			for (JsonElement element : interestRates) {
				JsonObject interestRate = element.getAsJsonObject();
				String taxType = OIDFJSON.getStringOrNull(interestRate.get("taxType"));
				String taxPeriodicity = OIDFJSON.getStringOrNull(interestRate.get("taxPeriodicity"));

				if ("NOMINAL".equals(taxType) && "AA".equals(taxPeriodicity)) {
					hasNominalAA = true;
				}
				if ("EFETIVA".equals(taxType) && "AA".equals(taxPeriodicity)) {
					hasEfetivaAA = true;
				}
			}

			if (!hasNominalAA || !hasEfetivaAA) {
				throw error("Contract interestRates did not contain both a NOMINAL/AA entry and an EFETIVA/AA entry", args(
					"hasNominalAA", hasNominalAA,
					"hasEfetivaAA", hasEfetivaAA,
					"interestRates", interestRates
				));
			}

			logSuccess("Contract interestRates contains both a NOMINAL/AA entry and an EFETIVA/AA entry");
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}