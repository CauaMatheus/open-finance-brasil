package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GenerateRecurringPaymentRetryBodyWithInvalidDate extends GenerateRecurringPaymentRetryBody {

	@Override
	@PreEnvironment(strings = "endToEndId")
	@PostEnvironment(required = "brazilPixPaymentRetryBody")
	public Environment evaluate(Environment env) {
		String date = editDateToInvalidFormat(getDateFromEnvironment(env));

		String endToEndId = env.getString("endToEndId");

		JsonObject brazilPixPaymentRetryBodyData = new JsonObject();
		brazilPixPaymentRetryBodyData.addProperty("endToEndId", endToEndId);
		brazilPixPaymentRetryBodyData.addProperty("date", date);

		JsonObject brazilPixPaymentRetryBody = new JsonObject();
		brazilPixPaymentRetryBody.add("data", brazilPixPaymentRetryBodyData);

		env.putObject("brazilPixPaymentRetryBody", brazilPixPaymentRetryBody);

		logSuccess("Generated recurring payment retry body with invalid date",
			args("brazilPixPaymentRetryBody", brazilPixPaymentRetryBody));

		return env;
	}

	protected String editDateToInvalidFormat(String dateStr) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate parsed = LocalDate.parse(dateStr, formatter);
		return parsed.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}
}
