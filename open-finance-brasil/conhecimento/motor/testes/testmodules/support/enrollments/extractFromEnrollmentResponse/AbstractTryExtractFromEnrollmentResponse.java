package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

/**
 * Like {@link AbstractExtractFromEnrollmentResponse}, but treats the field being absent as a legitimate
 * outcome rather than an error.
 */
public abstract class AbstractTryExtractFromEnrollmentResponse extends AbstractEnrollmentResponseFieldCondition {

	protected abstract String envVarName();

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		Optional<String> fieldValue = extractFieldValue(env);

		if (fieldValue.isPresent()) {
			env.putString(envVarName(), fieldValue.get());
			logSuccess("Successfully extracted " + fieldName(), args(fieldName(), fieldValue.get()));
		} else {
			logSuccess(fieldName() + " is not present in the enrollments response");
		}

		return env;
	}
}
