package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public  class AddExpirationPlus180DaysToConsentRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "consent_endpoint_request" )
	@PostEnvironment(required = "consent_endpoint_request")
	public Environment evaluate(Environment env) {
		JsonObject consentRequest = env.getObject("consent_endpoint_request");
		JsonObject data = consentRequest.getAsJsonObject("data");

		String expirationDateTime = expirationDate180DaysAtEndOfDay();
		data.addProperty("expirationDateTime", expirationDateTime);

		logSuccess("Added expiration time to consent request", args("consent_endpoint_request", consentRequest));
		return env;
	}

	protected String expirationDate180DaysAtEndOfDay() {
		ZonedDateTime endOfDay = Instant.now()
			.atZone(ZoneOffset.UTC)
			.plusDays(180)
			.withHour(23)
			.withMinute(59)
			.withSecond(59)
			.withNano(0);

		return DateTimeFormatter.ISO_INSTANT.format(endOfDay.toInstant());
	}
}
