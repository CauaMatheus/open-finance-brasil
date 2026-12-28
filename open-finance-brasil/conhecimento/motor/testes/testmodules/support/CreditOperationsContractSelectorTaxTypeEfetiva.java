package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class CreditOperationsContractSelectorTaxTypeEfetiva extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		JsonObject data = getContractData(env);

		boolean hasEfetivaAA = false;
		if (data.has("interestRates")) {
			for (JsonElement el : data.getAsJsonArray("interestRates")) {
				JsonObject rate = el.getAsJsonObject();
				if (rate.has("taxType") && !rate.get("taxType").isJsonNull() && OIDFJSON.getString(rate.get("taxType")).equals("EFETIVA") &&
					rate.has("taxPeriodicity") && !rate.get("taxPeriodicity").isJsonNull() && OIDFJSON.getString(rate.get("taxPeriodicity")).equals("AA")) {
					hasEfetivaAA = true;
					break;
				}
			}
		}
		if (!hasEfetivaAA) {
			throw error("Selected contract has no interestRates entry with taxType set as EFETIVA and taxPeriodicity set as AA, no further processing required.");
		}

		env.putString("taxType", "EFETIVA");
		logSuccess("Confirmed contract has an interestRates entry with taxType EFETIVA and taxPeriodicity AA");
		return env;
	}

	private JsonObject getContractData(Environment env) {
		JsonObject body;
		try {
			body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
		} catch (ParseException e) {
			throw error("Could not parse body");
		}
		JsonObject data = body.getAsJsonObject("data");
		if (data == null) {
			throw error("Data field is missing, no further processing required.");
		}
		return data;
	}

}
