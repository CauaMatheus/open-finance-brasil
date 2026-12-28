package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;

public class SelectAPDNCodeLocalInstrumentWithApdnConfig extends AbstractPaymentLocalInstrumentCondtion {

	@Override
	protected String getLocalInstrument() {
		return "APDN";
	}

	@Override
	protected JsonObject getPaymentConsentObject(JsonObject resourceConfig) {
		JsonElement brazilApdnPaymentConsent = resourceConfig.get("brazilApdnPaymentConsent");
		if (brazilApdnPaymentConsent != null && brazilApdnPaymentConsent.isJsonObject()) {
			return brazilApdnPaymentConsent.getAsJsonObject();
		} else {
			String massage = "Test cannot continue because brazilApdnPaymentConsent cannot be " +
				"parsed. -> Show View Button -> Display brazilApdnPaymentConsent right below";
			throw error(massage, args("brazilApdnPaymentConsent", brazilApdnPaymentConsent));
		}
	}
}
