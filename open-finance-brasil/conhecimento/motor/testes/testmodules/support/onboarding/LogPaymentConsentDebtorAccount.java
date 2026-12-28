package net.openid.conformance.openbanking_brasil.testmodules.support.onboarding;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class LogPaymentConsentDebtorAccount extends AbstractCondition {

	private static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
					.orElseThrow(() -> error("Could not extract body from response"))
			);
			JsonObject debtorAccount = Optional.ofNullable(body.get("data"))
				.filter(JsonElement::isJsonObject)
				.map(data -> data.getAsJsonObject().get("debtorAccount"))
				.filter(JsonElement::isJsonObject)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("debtorAccount was not returned in the payment consent", args("body", body)));

			logSuccess("Debtor account selected by the user", args("debtorAccount", debtorAccount));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
		return env;
	}
}
