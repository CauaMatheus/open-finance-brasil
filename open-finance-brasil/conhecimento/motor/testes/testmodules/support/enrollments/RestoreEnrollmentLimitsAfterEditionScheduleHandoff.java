package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import static org.apache.commons.lang3.StringUtils.isEmpty;

public class RestoreEnrollmentLimitsAfterEditionScheduleHandoff extends AbstractCondition {

	@Override
	@PostEnvironment(strings = {"enrollment_id", "client_id", "user_id"}, required = "fido_keys_jwk")
	public Environment evaluate(Environment env) {
		String enrollmentId = env.getString("config", "enrollment_id");
		if (isEmpty(enrollmentId)) {
			throw error("enrollment_id is not set in the configuration");
		}

		String clientId = env.getString("config", "client_id");
		if (isEmpty(clientId)) {
			throw error("client_id is not set in the configuration");
		}

		JsonElement credentialElement = env.getElementFromObject("config", "credential");
		if (credentialElement == null || !credentialElement.isJsonObject()) {
			throw error("credential is not set in the configuration");
		}
		JsonObject credential = credentialElement.getAsJsonObject();

		String userId = env.getString("config", "user_id");
		if (isEmpty(userId)) {
			throw error("user_id is not set in the configuration");
		}

		env.putString("enrollment_id", enrollmentId);
		env.putString("client_id", clientId);
		env.putObject("fido_keys_jwk", credential.deepCopy());
		env.putString("user_id", userId);

		logSuccess("Restored enrollment_id, client_id, credential and user_id from the schedule handoff",
			args("enrollment_id", enrollmentId, "client_id", clientId, "user_id", userId));

		return env;
	}
}
