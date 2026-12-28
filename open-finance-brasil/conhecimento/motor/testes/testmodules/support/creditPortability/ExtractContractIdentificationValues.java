package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class ExtractContractIdentificationValues extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = {"contractNumber", "ipocCode"})
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			if (!body.has("data") || !body.getAsJsonObject("data").has("contractNumber") || !body.getAsJsonObject("data").has("ipocCode")) {
				throw error("Missing 'data.contractNumber' or 'data.ipocCode' field in response body", args("body", body));
			}

			String contractNumber = OIDFJSON.getString(body.getAsJsonObject("data").get("contractNumber"));
			env.putString("contractNumber", contractNumber);

			String ipocCode = OIDFJSON.getString(body.getAsJsonObject("data").get("ipocCode"));
			env.putString("ipocCode", ipocCode);

			logSuccess("Extracted contractNumber & ipocCode",
				args("contractNumber", contractNumber,
					"ipocCode", ipocCode));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
