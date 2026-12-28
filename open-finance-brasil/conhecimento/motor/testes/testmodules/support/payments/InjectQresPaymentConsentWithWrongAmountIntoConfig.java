package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;

public class InjectQresPaymentConsentWithWrongAmountIntoConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonElement qresPaymentConsent = env.getElementFromObject("resource", "brazilQresPaymentConsent");
		if (qresPaymentConsent == null || !qresPaymentConsent.isJsonObject()) {
			throw error("Could not find resource.brazilQresPaymentConsent in the config");
		}

		JsonObject consentRequest = qresPaymentConsent.getAsJsonObject().deepCopy();
		JsonObject payment = consentRequest
			.getAsJsonObject("data")
			.getAsJsonObject("payment");

		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		payment.addProperty("date", currentDate.toString());

		String originalAmount = OIDFJSON.getString(payment.get("amount"));
		String mutatedAmount = new BigDecimal(originalAmount)
			.add(BigDecimal.ONE)
			.setScale(2, RoundingMode.HALF_UP)
			.toPlainString();
		payment.addProperty("amount", mutatedAmount);

		env.putObject("resource", "brazilPaymentConsent", consentRequest);
		logSuccess(String.format("QRES consent request body copied from config into brazilPaymentConsent with mutated amount %s BRL (was %s)", mutatedAmount, originalAmount),
			args("brazilPaymentConsent", consentRequest));
		return env;
	}
}