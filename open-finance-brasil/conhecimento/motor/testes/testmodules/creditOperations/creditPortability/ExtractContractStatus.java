package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class ExtractContractStatus extends AbstractCondition {
	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";
	public static final String CONTRACT_STATUS_ENV_KEY = "contract_status";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	@PostEnvironment(strings = CONTRACT_STATUS_ENV_KEY)
	public Environment evaluate(Environment env) {
		try {
			JsonObject responseBody = BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.orElseThrow(() -> error("Could not extract body from response")).getAsJsonObject();
			JsonElement dataElement = Optional.ofNullable(responseBody.get("data"))
				.orElseThrow(() -> error("Could not extract data from body", args("body", responseBody)));

			String contractStatus = extractContractStatus(dataElement);
			env.putString(CONTRACT_STATUS_ENV_KEY, contractStatus);

			logSuccess("Contract status extracted successfully", args("contract_status", contractStatus));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	private String extractContractStatus(JsonElement dataElement) {
		if (dataElement.isJsonArray()) {
			JsonArray contractsData = dataElement.getAsJsonArray();
			if (contractsData.size() > 0) {
				return extractContractStatusFromObject(contractsData.get(0).getAsJsonObject());
			} else {
				throw error("No contracts found in data array");
			}
		} else {
			return extractContractStatusFromObject(dataElement.getAsJsonObject());
		}
	}

	private String extractContractStatusFromObject(JsonObject contractData) {
		return OIDFJSON.getString(Optional.ofNullable(contractData.get("status"))
			.orElseThrow(() -> error("Could not extract status from data", args("data", contractData))));
	}
}

