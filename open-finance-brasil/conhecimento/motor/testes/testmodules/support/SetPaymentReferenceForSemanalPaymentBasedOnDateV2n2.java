package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class SetPaymentReferenceForSemanalPaymentBasedOnDateV2n2 extends AbstractSetPaymentReferenceV2n2 {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data in payments payload"));

		String date = Optional.ofNullable(data.get("date"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find date inside data payload"));
		data.addProperty("paymentReference", getPaymentReference(
			manipulateDate(date)));

		logSuccess("The paymentReference field has been set in the recurring payments request body",
			args("data", data));

		return env;
	}

	@Override
	protected String getPaymentReference(String date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate startDate = LocalDate.parse(date, formatter);
		LocalDate newDate = startDate.plusDays(0);
		return "R/" + newDate.format(formatter) + "/P1W";
	}
}
