package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.enums.PaymentStatusEnumV2;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";
	public static final String CONSENT_RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String CONSENT_ID_ENV_KEY = "consent_id";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		List<JsonObject> settledPayments = settledPayments(env);
		if (settledPayments.isEmpty()) {
			logSuccess("No payment in the response is in ACSC status, so there is no settlement to check");
			return env;
		}

		for (JsonObject payment : settledPayments) {
			String creditorIspb = ispbOf(payment, "creditorAccount")
				.orElseThrow(() -> error("Could not check the institution of a payment in ACSC status, because creditorAccount.ispb is missing from the payment response",
					args("payment", payment)));
			Optional<String> consentId = ExtractAuthorisedConsentDebtorAccountIspb.consentIdOf(payment)
				.or(() -> Optional.ofNullable(env.getString(CONSENT_ID_ENV_KEY)));
			String debtorIspb = ispbOf(payment, "debtorAccount")
				.or(() -> consentId.flatMap(id -> ExtractAuthorisedConsentDebtorAccountIspb.storedDebtorIspb(env, id)))
				.or(() -> consentId.flatMap(id -> ExtractAuthorisedConsentDebtorAccountIspb.authorisedDebtorIspbFromResponse(env, CONSENT_RESPONSE_ENV_KEY, id)))
				.orElseThrow(() -> error("Could not check the institution of a payment in ACSC status, because debtorAccount.ispb is missing from the payment response and from the authorised consent of this payment",
					args("payment", payment, "consent ID", consentId.orElse("none"))));

			if (debtorIspb.equals(creditorIspb)) {
				throw error("The payment reached ACSC with the debtor account and the creditor account at the same institution. This test requires accounts at different institutions, because a payment between accounts at the same institution can be settled by book transfer inside the account holder",
					args("debtorAccount ispb", debtorIspb, "creditorAccount ispb", creditorIspb, "payment", payment));
			}
		}

		logSuccess("Every payment in ACSC status has the debtor account and the creditor account at different institutions",
			args("settled payments", settledPayments.size()));
		return env;
	}

	private List<JsonObject> settledPayments(Environment env) {
		JsonElement data = bodyOf(env, RESPONSE_ENV_KEY)
			.map(body -> body.get("data"))
			.orElseThrow(() -> error("Could not extract data from the payment response"));

		JsonArray payments = new JsonArray();
		if (data.isJsonArray()) {
			payments.addAll(data.getAsJsonArray());
		} else {
			payments.add(data);
		}

		List<JsonObject> settled = new ArrayList<>();
		for (JsonElement payment : payments) {
			if (payment.isJsonObject() && isSettled(payment.getAsJsonObject())) {
				settled.add(payment.getAsJsonObject());
			}
		}
		return settled;
	}

	private boolean isSettled(JsonObject payment) {
		return ExtractAuthorisedConsentDebtorAccountIspb.stringOf(payment, "status")
			.map(PaymentStatusEnumV2.ACSC.toString()::equals)
			.orElse(false);
	}

	private Optional<String> ispbOf(JsonObject parent, String accountField) {
		return Optional.ofNullable(parent.get(accountField))
			.filter(JsonElement::isJsonObject)
			.flatMap(account -> ExtractAuthorisedConsentDebtorAccountIspb.stringOf(account.getAsJsonObject(), "ispb"));
	}

	private Optional<JsonObject> bodyOf(Environment env, String responseKey) {
		try {
			String body = env.getString(responseKey, "body");
			if (body == null || body.isBlank()) {
				return Optional.empty();
			}
			return BodyExtractor.bodyFrom(env, responseKey)
				.filter(JsonElement::isJsonObject)
				.map(JsonElement::getAsJsonObject);
		} catch (ParseException | JsonParseException | IllegalStateException | IllegalArgumentException | OIDFJSON.UnexpectedJsonTypeException e) {
			throw error("Could not parse the body", args("response", responseKey));
		}
	}
}
