package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class RemoveIbgeTownCodeFromPaymentConsentConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("config", "resource.brazilPaymentConsent.data.payment"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource.brazilPaymentConsent.data.payment in the config"));

		payment.remove("ibgeTownCode");

		logSuccess("The \"ibgeTownCode\" field has been removed from the payment consent config",
			args("payment", payment));
		return env;
	}
}
