package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class EditRecurringPaymentsConsentBodyToSetExpirationTo180DaysInTheFuture extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(consentElement -> consentElement.getAsJsonObject().getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data field in consents payload"));

		JsonObject recurringConfiguration = Optional.ofNullable(data.getAsJsonObject("recurringConfiguration"))
			.orElseThrow(() -> error("Unable to find recurringConfiguration field in data"));

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");
		LocalDateTime currentDateTime = ZonedDateTime.now(ZoneOffset.UTC).toLocalDateTime();
		LocalDateTime dateTime = currentDateTime.plusDays(180);
		String formattedDateTime = addExpirationDateTime(recurringConfiguration, dateTime, formatter);
		data.addProperty("expirationDateTime", formattedDateTime);

		logSuccess("The expirationDateTime field has been set to 180 days in the future",
			args("data", data));

		return env;
	}

	private String addExpirationDateTime(JsonObject recurringConfiguration, LocalDateTime expirationDateTime, DateTimeFormatter formatter) {

		if(recurringConfiguration.has("automatic")){
			expirationDateTime = expirationDateTime.withHour(23).withMinute(59).withSecond(59);
		}

		return expirationDateTime.format(formatter);
	}
}
