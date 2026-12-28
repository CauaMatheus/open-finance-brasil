package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;

public class AddQrdnPaymentConsentRequestBodyToConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonElement paymentConsent = env.getElementFromObject("config", "resource.brazilQrdnPaymentConsent");
		if (paymentConsent == null || !paymentConsent.isJsonObject()) {
			throw error("Could not find resource.brazilQrdnPaymentConsent in the config");
		}

		JsonObject consentRequest = paymentConsent.getAsJsonObject().deepCopy();
		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		consentRequest.getAsJsonObject("data").getAsJsonObject("payment")
			.addProperty("date", currentDate.toString());

		env.putObject("config", "resource.brazilPaymentConsent", consentRequest);
		logSuccess("QRDN consent request body was added to the config",
			args("consentRequest", consentRequest));
		return env;
	}
}
