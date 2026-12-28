package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;
import java.util.Set;


public abstract class AbstractEnsureContractStatusReasonReasonTypeWasX extends AbstractCondition {
	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	private String reasonType;

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		String expectedStatus = getExpectedReasonType();
		if (!checkContractStatus(env)) {
			throw error("Contract statusReason is not what was expected", args("Expected", expectedStatus, "Actual", reasonType));
		}
		logSuccess("Contract status is what was expected", args("Expected", expectedStatus, "Status", reasonType));
		return env;
	}

	protected boolean checkContractStatus(Environment env) {
		try {
			JsonObject responseBody = BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.orElseThrow(() -> error("Could not extract body from response")).getAsJsonObject();
			JsonElement dataElement = Optional.ofNullable(responseBody.get("data"))
				.orElseThrow(() -> error("Could not extract data from body", args("body", responseBody)));
			JsonElement statusReasonElement = Optional.ofNullable(dataElement.getAsJsonObject().get("statusReason"))
				.orElseThrow(() -> error("Could not extract statusReason from data", args("data", dataElement)));

			return checkContractStatus(statusReasonElement.getAsJsonObject());

		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	private boolean checkContractStatus(JsonObject contractData) {
		reasonType = OIDFJSON.getString(Optional.ofNullable(contractData.get("reasonType"))
			.orElseThrow(() -> error("Could not extract reasonType from data", args("data", contractData))));

		String expectedStatus = getExpectedReasonType();
		Set<String> reasonTypePossibleValues = getReasonTypePossibleValues();

		if (!reasonTypePossibleValues.contains(reasonType)) {
			throw error("Unexpected reasonType value", args("expectedValues", reasonTypePossibleValues, "actualValue", reasonType));
		}

		return expectedStatus.contains(reasonType);
	}

	protected abstract String getExpectedReasonType();

	protected abstract Set<String> getReasonTypePossibleValues();

	public String getReasonType() {
		return reasonType;
	}
}
