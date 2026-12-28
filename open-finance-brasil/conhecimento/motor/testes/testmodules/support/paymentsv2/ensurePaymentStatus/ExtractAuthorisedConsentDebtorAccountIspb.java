package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;
import java.util.Set;

public class ExtractAuthorisedConsentDebtorAccountIspb extends AbstractCondition {

	public static final String CONSENT_RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String DEBTOR_ISPBS_ENV_KEY = "authorised_consent_debtor_account_ispbs";
	private static final Set<String> AUTHORISED_OR_LATER = Set.of("AUTHORISED", "CONSUMED", "REVOKED");

	@Override
	public Environment evaluate(Environment env) {
		Optional<JsonObject> data = consentData(env, CONSENT_RESPONSE_ENV_KEY);
		if (data.isEmpty()) {
			log("The consent response has no readable data object, so no debtor account ISPB is stored");
			return env;
		}

		Optional<String> status = stringOf(data.get(), "status");
		if (status.filter(AUTHORISED_OR_LATER::contains).isEmpty()) {
			log("The consent has not been authorised, so no debtor account ISPB is stored", args("status", status.orElse("none")));
			return env;
		}

		Optional<String> consentId = consentIdOf(data.get());
		if (consentId.isEmpty()) {
			log("The consent response has no consent ID, so no debtor account ISPB is stored", args("status", status.get()));
			return env;
		}

		Optional<String> ispb = debtorIspbOf(data.get());
		if (ispb.isEmpty()) {
			log("The consent response has no debtorAccount.ispb, so no debtor account ISPB is stored", args("status", status.get(), "consent ID", consentId.get()));
			return env;
		}

		JsonObject stored = Optional.ofNullable(env.getObject(DEBTOR_ISPBS_ENV_KEY)).orElseGet(JsonObject::new);
		stored.addProperty(consentId.get(), ispb.get());
		env.putObject(DEBTOR_ISPBS_ENV_KEY, stored);
		logSuccess("Stored the debtor account ISPB of the authorised consent", args("status", status.get(), "consent ID", consentId.get(), "debtorAccount ispb", ispb.get()));
		return env;
	}

	public static Optional<String> storedDebtorIspb(Environment env, String consentId) {
		return Optional.ofNullable(env.getObject(DEBTOR_ISPBS_ENV_KEY))
			.flatMap(stored -> stringOf(stored, consentId));
	}

	public static Optional<String> authorisedDebtorIspbFromResponse(Environment env, String responseKey, String consentId) {
		return consentData(env, responseKey)
			.filter(data -> stringOf(data, "status").filter(AUTHORISED_OR_LATER::contains).isPresent())
			.filter(data -> consentIdOf(data).filter(consentId::equals).isPresent())
			.flatMap(ExtractAuthorisedConsentDebtorAccountIspb::debtorIspbOf);
	}

	public static Optional<String> consentIdOf(JsonObject data) {
		return stringOf(data, "consentId").or(() -> stringOf(data, "recurringConsentId"));
	}

	private static Optional<JsonObject> consentData(Environment env, String responseKey) {
		try {
			String body = env.getString(responseKey, "body");
			if (body == null || body.isBlank()) {
				return Optional.empty();
			}
			return BodyExtractor.bodyFrom(env, responseKey)
				.filter(JsonElement::isJsonObject)
				.map(parsed -> parsed.getAsJsonObject().get("data"))
				.filter(JsonElement::isJsonObject)
				.map(JsonElement::getAsJsonObject);
		} catch (ParseException | JsonParseException | IllegalStateException | IllegalArgumentException | OIDFJSON.UnexpectedJsonTypeException e) {
			return Optional.empty();
		}
	}

	private static Optional<String> debtorIspbOf(JsonObject data) {
		return Optional.ofNullable(data.get("debtorAccount"))
			.filter(JsonElement::isJsonObject)
			.flatMap(account -> stringOf(account.getAsJsonObject(), "ispb"));
	}

	public static Optional<String> stringOf(JsonObject parent, String field) {
		return Optional.ofNullable(parent.get(field))
			.filter(element -> element.isJsonPrimitive() && element.getAsJsonPrimitive().isString())
			.map(OIDFJSON::getString);
	}
}
