package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class EnsurePaymentToBeCreatedDebtorAndCreditorIspbAreDifferent extends AbstractCondition {

	public static final String REQUEST_ENV_KEY = "resource";
	public static final String REQUEST_BODY_PATH = "brazilPixPayment.data";
	public static final String CONSENT_RESPONSE_ENV_KEY = "consent_endpoint_response_full";
	public static final String CONSENT_ID_ENV_KEY = "consent_id";

	@Override
	@PreEnvironment(required = REQUEST_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject requestData = Optional.ofNullable(env.getElementFromObject(REQUEST_ENV_KEY, REQUEST_BODY_PATH))
			.filter(JsonElement::isJsonObject)
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not check the institutions before creating the payment, because the payment request body has no data object"));

		String creditorIspb = Optional.ofNullable(requestData.get("creditorAccount"))
			.filter(JsonElement::isJsonObject)
			.flatMap(account -> ExtractAuthorisedConsentDebtorAccountIspb.stringOf(account.getAsJsonObject(), "ispb"))
			.orElseThrow(() -> error("Could not check the institutions before creating the payment, because creditorAccount.ispb is missing from the payment request body",
				args("request data", requestData)));

		Optional<String> consentId = ExtractAuthorisedConsentDebtorAccountIspb.consentIdOf(requestData)
			.or(() -> Optional.ofNullable(env.getString(CONSENT_ID_ENV_KEY)));
		String debtorIspb = consentId.flatMap(id -> ExtractAuthorisedConsentDebtorAccountIspb.storedDebtorIspb(env, id))
			.or(() -> consentId.flatMap(id -> ExtractAuthorisedConsentDebtorAccountIspb.authorisedDebtorIspbFromResponse(env, CONSENT_RESPONSE_ENV_KEY, id)))
			.orElseThrow(() -> error("Could not check the institutions before creating the payment, because debtorAccount.ispb is missing from the authorised consent of this payment",
				args("consent ID", consentId.orElse("none"))));

		if (debtorIspb.equals(creditorIspb)) {
			throw error("The creditor account of the payment about to be created is at the same institution as the debtor account of the authorised consent. This test requires accounts at different institutions, because a payment between accounts at the same institution can be settled by book transfer inside the account holder, so the payment is not created",
				args("debtorAccount ispb", debtorIspb, "creditorAccount ispb", creditorIspb, "consent ID", consentId.orElse("none")));
		}

		logSuccess("The creditor account of the payment about to be created and the debtor account of the authorised consent are at different institutions",
			args("debtorAccount ispb", debtorIspb, "creditorAccount ispb", creditorIspb, "consent ID", consentId.orElse("none")));
		return env;
	}
}
