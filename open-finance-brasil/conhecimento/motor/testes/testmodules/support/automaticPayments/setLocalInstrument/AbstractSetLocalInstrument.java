package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setLocalInstrument;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public abstract class AbstractSetLocalInstrument extends AbstractCondition {

	protected abstract String localInstrument();

	@Override
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data in payments payload"));

		data.addProperty("localInstrument", localInstrument());
		logSuccess("The localInstrument value has been set", args("localInstrument", localInstrument()));
		return env;
	}
}
