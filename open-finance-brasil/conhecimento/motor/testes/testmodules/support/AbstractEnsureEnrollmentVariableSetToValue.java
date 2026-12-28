package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.AbstractExtractFromEnrollmentResponse;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;
import java.util.Optional;

public abstract class AbstractEnsureEnrollmentVariableSetToValue extends AbstractExtractFromEnrollmentResponse {

	protected abstract String value();

	protected boolean variableIsOptional() {
		return false;
	}

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		if (variableIsOptional()) {
			Optional<String> fieldValue = Optional.ofNullable(bodyFrom(env))
				.map(JsonElement::getAsJsonObject)
				.map(body -> body.getAsJsonObject("data"))
				.map(data -> data.get(fieldName()))
				.map(OIDFJSON::getString);

			if (fieldValue.isEmpty()) {
				logSuccess(String.format("data.%s not present in response — skipping validation (field is optional)", fieldName()));
				return env;
			}

			env.putString(envVarName(), fieldValue.get());
		} else {
			super.evaluate(env);
		}

		if (!env.getString(envVarName()).equalsIgnoreCase(value())) {
			throw error("Value is incorrect", Map.of("Variable name", envVarName(), "Expected value", value()));
		}
		logSuccess("Value is correct", Map.of("Variable name", envVarName(), "Expected value", value()));

		return env;
	}
}
