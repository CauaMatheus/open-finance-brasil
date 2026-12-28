package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.enums.ConsentPaymentPurposeEnum;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public abstract class AbstractAddPurposeToConsentRequest extends AbstractCondition {

	protected abstract ConsentPaymentPurposeEnum getPurpose();

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject request = Optional.ofNullable(env.getElementFromObject("resource", getConsentConfigKey()))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource." + getConsentConfigKey() + " in the environment"));
		JsonObject payment = Optional.ofNullable(request.getAsJsonObject("data"))
			.map(data -> data.getAsJsonObject("payment"))
			.orElseThrow(() -> error("Could not find payment object in request body", args("body", request)));

		payment.addProperty("purpose", getPurpose().toString());
		logSuccess("The purpose field has been added to the payment object in the POST consents request body", args("body", request, "purpose", getPurpose()));

		return env;
	}

	protected String getConsentConfigKey() {
		return "brazilPaymentConsent";
	}
}
