package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class InsertRandomConfiguredAmountIntoPaymentsAndPaymentsConsentsResources extends AbstractInsertRandomAmountIntoPaymentsAndPaymentsConsentsResources {

	@Override
	@PreEnvironment(required = {"resource", "config"})
	public Environment evaluate(Environment env) {
		return super.evaluate(env);
	}

	@Override
	protected String getBaseAmount(Environment env) {
		String paymentAmount = Optional.ofNullable(env.getString("config", "resource.paymentAmount"))
			.orElseThrow(() -> error("Could not find resource.paymentAmount in config. " +
				"Please ensure the test configuration includes the paymentAmount field."));

		// Extract the integer part from the configured amount (e.g., "100.50" -> "100")

		return paymentAmount.contains(".") ?
			paymentAmount.substring(0, paymentAmount.indexOf('.')) :
			paymentAmount;
	}
}

