package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class CheckContractDoesNotHaveWarranty extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			JsonArray data = body.getAsJsonArray("data");
			boolean hasNoWarranty = data == null || data.isEmpty();

			env.putBoolean("contract_warranty_check", hasNoWarranty);

			logSuccess("Checked contract has no warranty", args(
				"contractId", env.getString("contractId"),
				"hasNoWarranty", hasNoWarranty
			));

			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}