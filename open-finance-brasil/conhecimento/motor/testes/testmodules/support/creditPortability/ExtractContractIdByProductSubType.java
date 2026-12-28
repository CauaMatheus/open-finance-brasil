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
import java.util.Optional;

public class ExtractContractIdByProductSubType extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		String expectedProductSubType = env.getString("productSubType");

		if (expectedProductSubType == null || expectedProductSubType.isEmpty()) {
			throw error("Missing or empty 'productSubType' in environment");
		}

		JsonObject body;
		try {
			body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
		} catch (ParseException e) {
			throw error("Could not parse body", e);
		}

		JsonArray data = Optional.ofNullable(body.get("data"))
			.orElse(new JsonArray())
			.getAsJsonArray();
		JsonArray matchingContractIds = new JsonArray();
		JsonObject contractIdCompanyCnpjMap = new JsonObject();

		for (JsonElement element : data) {
			JsonObject contract = element.getAsJsonObject();
			String currentProductSubType = OIDFJSON.getString(contract.get("productSubType"));

			if (expectedProductSubType.equals(currentProductSubType)) {
				String contractId = OIDFJSON.getString(contract.get("contractId"));
				String companyCnpj = OIDFJSON.getString(contract.get("companyCnpj"));

				matchingContractIds.add(contractId);
				contractIdCompanyCnpjMap.addProperty(contractId, companyCnpj);
			}
		}
		if (matchingContractIds.isEmpty()) {
			throw error("No contract found with matching productSubType", args(
				"expected_productSubType", expectedProductSubType,
				"data", data
			));
		}

		JsonObject wrapper = new JsonObject();
		wrapper.add("contractIds", matchingContractIds);
		env.putObject("contractIds", wrapper);
		env.putObject("contractIdCompanyCnpjMap", contractIdCompanyCnpjMap);

		logSuccess("Found contracts with expected productSubType and companyCnpj", args(
			"productSubType", expectedProductSubType,
			"contractIds", matchingContractIds,
			"contractIdCompanyCnpjMap", contractIdCompanyCnpjMap
		));

		return env;

	}
}
