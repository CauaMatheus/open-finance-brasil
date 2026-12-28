package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class RemoveQrCodeFromPaymentConsentConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonObject details = Optional.ofNullable(env.getElementFromObject("config", "resource.brazilPaymentConsent.data.payment.details"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource.brazilPaymentConsent.data.payment.details in the config"));

		details.remove("qrCode");

		logSuccess("The \"qrCode\" field has been removed from the payment consent config",
			args("details", details));
		return env;
	}
}
