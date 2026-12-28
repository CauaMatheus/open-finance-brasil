package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;

public class SelectPaymentConsentWithApdnCode extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	@PostEnvironment(required = "consent_endpoint_request")
	public Environment evaluate(Environment env) {
		JsonElement paymentConsent = env.getElementFromObject("resource", "brazilApdnPaymentConsent");
		if (paymentConsent == null) {
			throw error("As 'payments' is included in the 'scope' within the test configuration, a payment consent request JSON object with APDN must also be provided in the test configuration.");
		}
		JsonObject consentRequestObject = paymentConsent.getAsJsonObject();
		validate(consentRequestObject);

		JsonObject data = consentRequestObject.getAsJsonObject("data");
		JsonObject payment = data.getAsJsonObject("payment");

		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));

		log("Setting date in consent config to current date: " + currentDate);
		payment.addProperty("date", currentDate.toString());
		logSuccess("Successfully added current date to consent config", payment);

		JsonObject details = payment.getAsJsonObject("details");

		String localInstrument = OIDFJSON.getString(details.get("localInstrument"));
		if (!"APDN".equals(localInstrument)) {
			throw error("LocalInstrument on APDN consent was not APDN", Map.of("localInstrument", localInstrument));
		}

		JsonElement qrCode = details.get("qrCode");
		if (qrCode == null) {
			throw error("Qrcode not present");
		}

		JsonElement payloadJws = details.get("payloadJWS");
		if (payloadJws == null) {
			throw error("payloadJWS not present");
		}

		env.putObject("consent_endpoint_request", consentRequestObject);

		logSuccess(args("consent_endpoint_request", paymentConsent));
		return env;
	}

	private void validate(JsonObject consentConfig) {
		JsonElement element = validate("data", consentConfig);
		validate("loggedUser", element.getAsJsonObject());
		validate("creditor", element.getAsJsonObject());
		validate("payment", element.getAsJsonObject());
	}

	private JsonElement validate(String element, JsonObject object) {
		if (!object.has(element)) {
			throw error("Consent object must have " + element + " field");
		}
		return object.get(element);
	}
}
