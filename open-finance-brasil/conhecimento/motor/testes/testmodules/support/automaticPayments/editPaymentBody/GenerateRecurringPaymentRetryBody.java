package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class GenerateRecurringPaymentRetryBody extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource", strings = "endToEndId")
	@PostEnvironment(required = "brazilPixPaymentRetryBody")
	public Environment evaluate(Environment env) {
		String date = getDateFromEnvironment(env);

		String endToEndId = env.getString("endToEndId");

		JsonObject brazilPixPaymentRetryBodyData = new JsonObject();
		brazilPixPaymentRetryBodyData.addProperty("endToEndId", endToEndId);
		brazilPixPaymentRetryBodyData.addProperty("date", date);

		JsonObject brazilPixPaymentRetryBody = new JsonObject();
		brazilPixPaymentRetryBody.add("data", brazilPixPaymentRetryBodyData);

		env.putObject("brazilPixPaymentRetryBody", brazilPixPaymentRetryBody);

		return env;
	}

	protected String getDateFromEnvironment(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data in payments payload"));

		return Optional.ofNullable(data.get("date"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find date field in payments payload", args("data", data)));
	}
}
