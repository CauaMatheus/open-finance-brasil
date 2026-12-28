package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTestWithoutRefreshToken.setConfigurationFieldsForRetryTest;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTest.AbstractSetConfigurationFieldsForRetryTest;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractSetConfigurationFieldsForRetryTestWithoutRefreshToken extends AbstractSetConfigurationFieldsForRetryTest {

	@Override
	@PreEnvironment(required = "resource")
	@PostEnvironment(strings = { "consent_id" })
	public Environment evaluate(Environment env) {
		String consentId = env.getString("resource", getConsentIdPath(env));
		env.putString("consent_id", consentId);

		logSuccess("Loaded configuration fields from environment",
			args("consent_id", consentId));

		return env;
	}
}
