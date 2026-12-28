package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractExtractFromEnrollmentResponse extends AbstractEnrollmentResponseFieldCondition {

	protected abstract String envVarName();

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {

		String fieldValue = extractFieldValue(env).orElseThrow(() ->
			error(String.format("Could not find data.%s in enrollments response", fieldName())));

		env.putString(envVarName(), fieldValue);
		logSuccess("Successfully extracted " + fieldName(), args(fieldName(), fieldValue));

		return env;
	}
}
