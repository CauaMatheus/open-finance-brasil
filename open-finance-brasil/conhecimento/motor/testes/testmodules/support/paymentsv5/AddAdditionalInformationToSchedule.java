package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class AddAdditionalInformationToSchedule extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject request = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource.brazilPaymentConsent in the environment"));
		JsonObject schedule = Optional.ofNullable(request.getAsJsonObject("data"))
			.map(data -> data.getAsJsonObject("payment"))
			.map(payment -> payment.getAsJsonObject("schedule"))
			.orElseThrow(() -> error("Could not find schedule object in request body", args("body", request)));

		schedule.addProperty("additionalInformation", "string");
		logSuccess("The additionalInformation field has been added to the schedule object in the POST consents request body", args("body", request));

		return env;
	}
}
