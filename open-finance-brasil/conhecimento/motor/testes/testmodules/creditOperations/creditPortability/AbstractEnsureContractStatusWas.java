package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;


public abstract class AbstractEnsureContractStatusWas extends AbstractCondition {
	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	private String status;

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		List<String> expectedStatuses = getExpectedStatuses();
		if (!checkContractStatus(env)) {
			throw error("Contract status is not what was expected", args("Expected", expectedStatuses, "Actual", status));
		}
		logSuccess("Contract status is what was expected", args("Expected", expectedStatuses, "Status", status));
		return env;
	}

	protected boolean checkContractStatus(Environment env) {
		try {
			JsonObject responseBody = BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.orElseThrow(() -> error("Could not extract body from response")).getAsJsonObject();
			JsonElement dataElement = Optional.ofNullable(responseBody.get("data"))
				.orElseThrow(() -> error("Could not extract data from body", args("body", responseBody)));

			return dataElement.isJsonArray() ?
				checkContractStatus(dataElement.getAsJsonArray()) : checkContractStatus(dataElement.getAsJsonObject());

		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	private boolean checkContractStatus(JsonArray contractsData) {
		for(JsonElement contractData : contractsData) {
			if(!checkContractStatus(contractData.getAsJsonObject())) {
				return false;
			}
		}
		return true;
	}

	private boolean checkContractStatus(JsonObject contractData) {
		status = OIDFJSON.getString(Optional.ofNullable(contractData.get("status"))
			.orElseThrow(() -> error("Could not extract status from data", args("data", contractData))));

		List<String> expectedStatuses = getExpectedStatuses();
		return expectedStatuses.contains(status);
	}

	protected abstract List<String> getExpectedStatuses();

	public String getStatus() {
		return status;
	}
}
