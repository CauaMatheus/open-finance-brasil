package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.editRequestBodyToAddClientExtensionResults;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class EditRiskSignalsRequestBodyToRemoveFields extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		JsonObject claims = Optional.ofNullable(
			env.getElementFromObject("resource_request_entity_claims", "data")
		).orElse(new JsonObject()).getAsJsonObject();

		for (String field : new String[]{"isRootedDevice", "screenBrightness", "elapsedTimeSinceBoot"}) {
			claims.remove(field);
		}

		logSuccess("Successfully edited risked signals request body to remove fields isRootedDevice, screenBrightness, elapsedTimeSinceBoot",
			args("request body", env.getObject("resource_request_entity_claims")));

		return env;
	}
}
