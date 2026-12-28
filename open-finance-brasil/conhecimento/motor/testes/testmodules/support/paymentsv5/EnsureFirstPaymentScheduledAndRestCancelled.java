package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.jsonAsserting.AbstractJsonAssertingCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class EnsureFirstPaymentScheduledAndRestCancelled extends AbstractJsonAssertingCondition {

	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonElement body = bodyFrom(env, RESPONSE_ENV_KEY);
		JsonElement dataElement = findByPath(body, "data");
		if (!dataElement.isJsonArray()) {
			throw error("data is not JSON array", args("data", dataElement));
		}

		JsonArray data = dataElement.getAsJsonArray();
		for (JsonElement paymentElement : data) {
			String endToEndId = OIDFJSON.getString(findByPath(paymentElement, "endToEndId"));
			LocalDate paymentDate = LocalDate.parse(endToEndId.substring(9, 17), FORMATTER);
			String status = OIDFJSON.getString(findByPath(paymentElement, "status"));
			if (isTomorrow(paymentDate) && !"SCHD".equals(status)) {
				throw error("First payment is not scheduled", args("payment", paymentElement));
			}
			if (!isTomorrow(paymentDate) && !"CANC".equals(status)) {
				throw error("Payment D+"+ ChronoUnit.DAYS.between(LocalDate.now(ZoneId.of("America/Sao_Paulo")), paymentDate) +" is not cancelled", args("payment", paymentElement));
			}
		}

		logSuccess("First payment is scheduled and all other payments are cancelled");

		return env;
	}

	private Boolean isTomorrow(LocalDate paymentDate){
		LocalDate tomorrow = LocalDate.now(ZoneId.of("America/Sao_Paulo")).plusDays(1);
		return paymentDate.getDayOfYear() == tomorrow.getDayOfYear() && paymentDate.getYear() == tomorrow.getYear();
	}
}
