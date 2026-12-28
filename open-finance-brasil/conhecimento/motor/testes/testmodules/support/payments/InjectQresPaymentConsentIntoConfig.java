package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;

public class InjectQresPaymentConsentIntoConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonElement qresPaymentConsent = env.getElementFromObject("resource", "brazilQresPaymentConsent");
		if (qresPaymentConsent == null || !qresPaymentConsent.isJsonObject()) {
			throw error("Could not find resource.brazilQresPaymentConsent in the config");
		}

		JsonObject consentRequest = qresPaymentConsent.getAsJsonObject().deepCopy();
		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		consentRequest.getAsJsonObject("data").getAsJsonObject("payment")
			.addProperty("date", currentDate.toString());

		env.putObject("resource", "brazilPaymentConsent", consentRequest);
		logSuccess("QRES consent request body copied from config into brazilPaymentConsent",
			args("brazilPaymentConsent", consentRequest));
		return env;
	}
}