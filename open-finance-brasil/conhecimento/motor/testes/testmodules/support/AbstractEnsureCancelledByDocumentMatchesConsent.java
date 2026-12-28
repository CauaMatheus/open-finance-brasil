package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureCancelledByDocumentMatchesConsent;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public abstract class AbstractEnsureCancelledByDocumentMatchesConsent extends AbstractCondition {

	public static final String CONSENT_RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String PAYMENT_RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = {CONSENT_RESPONSE_ENV_KEY, PAYMENT_RESPONSE_ENV_KEY})
	public Environment evaluate(Environment env) {
		JsonObject consentData = extractResponseFromEnv(env, CONSENT_RESPONSE_ENV_KEY).getAsJsonObject("data");
		JsonObject resourceData = extractResponseFromEnv(env, PAYMENT_RESPONSE_ENV_KEY).getAsJsonObject("data");

		String consentIdentification = Optional.ofNullable(getConsentIdentificationField(consentData))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Could not extract consent identification from consent response",
				args("data", consentData)));

		String cancelledByIdentification = Optional.ofNullable(
				resourceData.getAsJsonObject("cancellation")
					.getAsJsonObject("cancelledBy")
					.getAsJsonObject("document")
					.get("identification"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Could not extract cancelledBy identification from resource response",
				args("data", resourceData)));

		if (!consentIdentification.equals(cancelledByIdentification)) {
			throw error("payment cancellation identification does not match consent identification",
				args("consent identification", consentIdentification,
					"cancellation identification", cancelledByIdentification));
		}

		logSuccess("payment cancellation identification matches consent identification",
			args("consent identification", consentIdentification,
				"cancellation identification", cancelledByIdentification));

		return env;
	}

	protected JsonObject extractResponseFromEnv(Environment env, String envKey) {
		try {
			return BodyExtractor.bodyFrom(env, envKey)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	protected abstract JsonElement getConsentIdentificationField(JsonObject data);
}
