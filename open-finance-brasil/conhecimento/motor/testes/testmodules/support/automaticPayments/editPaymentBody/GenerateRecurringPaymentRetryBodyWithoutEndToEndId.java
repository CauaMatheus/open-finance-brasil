package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class GenerateRecurringPaymentRetryBodyWithoutEndToEndId extends GenerateRecurringPaymentRetryBody {

	@Override
	@PreEnvironment(required = "resource")
	@PostEnvironment(required = "brazilPixPaymentRetryBody")
	public Environment evaluate(Environment env) {
		String date = getDateFromEnvironment(env);

		JsonObject brazilPixPaymentRetryBodyData = new JsonObject();
		brazilPixPaymentRetryBodyData.addProperty("date", date);

		JsonObject brazilPixPaymentRetryBody = new JsonObject();
		brazilPixPaymentRetryBody.add("data", brazilPixPaymentRetryBodyData);

		env.putObject("brazilPixPaymentRetryBody", brazilPixPaymentRetryBody);

		logSuccess("Generated recurring payment retry body without endToEndId",
			args("brazilPixPaymentRetryBody", brazilPixPaymentRetryBody));

		return env;
	}
}
