package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class EnsureJourneyObjectIsPresent extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		String consentId;
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "consent_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
			JsonObject data = body.getAsJsonObject("data");
			if (data.has("recurringConsentId") || data.has("enrollmentId")) {
				consentId = env.getString("data_consent_id");
				if (data.has("recurringConsentId")) {
					String debtorAccountNumber = OIDFJSON.getString(data.getAsJsonObject("debtorAccount").
						get("number"));
					env.putString("debtor_account_number", debtorAccountNumber);
				}
			} else {
				consentId = Optional.ofNullable(env.getString("recurring_consent_id"))
					.orElse(env.getString("enrollment_id"));
			}

			if (!data.has("journey")) {
				throw error("Journey Object Missing");
			}

			JsonObject journey = data.getAsJsonObject("journey");

			boolean isLinked = OIDFJSON.getBoolean(journey.get("isLinked"));
			String linkId = OIDFJSON.getString(journey.get("linkId"));

			if (!isLinked || !linkId.equals(consentId)) {
				throw error("IsLinked and/or Linked Id do not match the requirement",
					args("journey", journey));
			}

			logSuccess("Journey Object is present and matches the requirement",
				args("journey", journey));

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}

		return env;
	}

}
