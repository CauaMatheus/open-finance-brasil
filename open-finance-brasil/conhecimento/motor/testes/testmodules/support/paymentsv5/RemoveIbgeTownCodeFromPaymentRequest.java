package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class RemoveIbgeTownCodeFromPaymentRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject request = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource.brazilPixPayment in the environment"));
		JsonArray dataArray = Optional.ofNullable(request.getAsJsonArray("data"))
			.orElseThrow(() -> error("Could not find data array in request body", args("body", request)));

		for (JsonElement dataElement : dataArray) {
			JsonObject data = dataElement.getAsJsonObject();
			data.remove("ibgeTownCode");
		}

		logSuccess("The ibgeTownCode field has been removed from all entries in the data array in the POST payments request body", args("body", request));

		return env;
	}
}
