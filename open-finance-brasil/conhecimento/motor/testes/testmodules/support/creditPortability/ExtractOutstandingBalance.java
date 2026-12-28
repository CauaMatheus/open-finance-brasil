package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class ExtractOutstandingBalance extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = "contract_outstanding_balance")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			JsonObject data = body.getAsJsonObject("data");
			if (data == null || !data.has("contractOutstandingBalance")) {
				throw error("Missing 'contractOutstandingBalance' in response body", args("body", body));
			}

			String amount = OIDFJSON.getString(data.get("contractOutstandingBalance"));
			env.putString("contract_outstanding_balance", amount);

			logSuccess("Extracted contractOutstandingBalance as string", args("amount", amount));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}
