package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EditRecurringPaymentsConsentBodyToSetConsentsExpiration extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {

		JsonObject consentRequest = Optional.ofNullable(env.getObject("consent_endpoint_request"))
			.map(consentElement -> consentElement.getAsJsonObject().getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data field in consents payload"));

		String expirationDateTime = OIDFJSON.getString(consentRequest.get("expirationDateTime"));

		JsonObject brazilPaymentConsentData = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(consentElement -> consentElement.getAsJsonObject().getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data field in brazilPaymentConsent payload"));

		brazilPaymentConsentData.addProperty("expirationDateTime", expirationDateTime);

		logSuccess("Consents ExpirationDateTime added to requestBody",
			args("expirationDateTime", expirationDateTime));

		return env;
	}
}
