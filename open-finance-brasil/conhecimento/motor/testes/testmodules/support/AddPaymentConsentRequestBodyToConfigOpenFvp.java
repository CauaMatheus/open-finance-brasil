package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class AddPaymentConsentRequestBodyToConfigOpenFvp extends AddPaymentConsentRequestBodyToConfig {
	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String loggedUserIdentification = extractFromConfigOrDie(env, "resource.loggedUserIdentification");
		String paymentAmount = "";
		Optional<String> businessEntityIdentification =
			Optional.ofNullable(env.getString("config", "resource.businessEntityIdentification"));

		JsonObject consentRequest = buildConsentRequest(
			loggedUserIdentification,
			paymentAmount,
			Optional.empty(),
			businessEntityIdentification,
			env
		);

		env.putObject("config", "resource.brazilPaymentConsent", consentRequest);
		logSuccess("Consent request body was added to the config (OpenFvp)", args("consentRequest", consentRequest));
		return env;
	}
}
