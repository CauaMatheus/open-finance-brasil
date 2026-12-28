package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;

import java.text.ParseException;
import java.util.Optional;

public class ExtractAndCopyDebtorFromEnrollmentResponse extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = {RESPONSE_ENV_KEY, "resource"})
	public Environment evaluate(Environment env) {

		JsonObject debtorAccount = Optional.ofNullable(bodyFrom(env))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.map(data -> data.getAsJsonObject("debtorAccount"))
			.orElseThrow(() -> error("Could not find data.debtorAccount in enrollments response"));

		JsonObject consent = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find brazilPaymentConsent in environment"));

		JsonObject data = consent.getAsJsonObject("data");
		if (data == null) {
			throw error("Could not find data in brazilPaymentConsent");
		}

		data.add("debtorAccount", debtorAccount);
		logSuccess("Successfully extracted and copied debtorAccount into brazilPaymentConsent", args("debtorAccount", debtorAccount));

		return env;
	}

	protected JsonElement bodyFrom(Environment environment) {
		try {
			return BodyExtractor.bodyFrom(environment, RESPONSE_ENV_KEY)
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}
}
