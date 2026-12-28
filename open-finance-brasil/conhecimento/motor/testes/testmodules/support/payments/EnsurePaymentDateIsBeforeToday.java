package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class EnsurePaymentDateIsBeforeToday extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		JsonObject body;
		try {
			body = BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
				.orElseThrow(() -> error("Could not extract body from response"))
				.getAsJsonObject();
		} catch (ParseException e) {
			throw error("Could not parse the response body");
		}

		JsonElement dataElement = Optional.ofNullable(body.get("data"))
			.orElseThrow(() -> error("Could not extract data from body", args("body", body)));

		checkPaymentDate(dataElement.getAsJsonObject());

		logSuccess("All payment dates are before today");
		return env;
	}

	private String getDateFromEndToEndId(String endToEndId) {
		try {
			return endToEndId.substring(9, 17);
		}
		catch (Exception e) {
			throw error("Could not parse the response body", e, args("endToEndId", endToEndId));
		}
	}


	private void checkPaymentDate(JsonObject paymentData) {
		String endToEndId = OIDFJSON.getString(Optional.ofNullable(paymentData.get("endToEndId"))
			.orElseThrow(() -> error("Could not extract endToEndId from payment data", args("paymentData", paymentData))));
		String dateStr = getDateFromEndToEndId(endToEndId);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		LocalDate paymentDate = LocalDate.parse(dateStr, formatter);

		LocalDate today = LocalDate.now(ZoneId.of("America/Sao_Paulo"));

		if (!paymentDate.isBefore(today)) {
			throw error("Payment date is not before today",
				args("paymentDate", paymentDate, "today", today));
		}
	}
}
