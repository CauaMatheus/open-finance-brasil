package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureCancelledByDocumentMatchesConsent;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class EnsureCancelledByDocumentMatchesConsentCreditorCpfCnpj extends AbstractEnsureCancelledByDocumentMatchesConsent {

	@Override
	protected JsonElement getConsentIdentificationField(JsonObject data) {
		return data.getAsJsonArray("creditors")
			.get(0)
			.getAsJsonObject()
			.get("cpfCnpj");
	}
}
