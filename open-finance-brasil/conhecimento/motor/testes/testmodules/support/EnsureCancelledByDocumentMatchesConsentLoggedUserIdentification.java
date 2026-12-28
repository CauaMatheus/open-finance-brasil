package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureCancelledByDocumentMatchesConsent;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class EnsureCancelledByDocumentMatchesConsentLoggedUserIdentification extends AbstractEnsureCancelledByDocumentMatchesConsent {

	@Override
	protected JsonElement getConsentIdentificationField(JsonObject data) {
		return data.getAsJsonObject("loggedUser")
			.getAsJsonObject("document")
			.get("identification");
	}
}
