package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition;

import java.util.Map;

public class CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmountNoLoggedUserId extends AbstractCreatePatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		return null;
	}

	@Override
	protected String getMaxVariableAmount() {
		return null;
	}

	@Override
	protected Map<String, Object> getLoggedUserDocumentFields(String loggedUserIdentification) {
		return Map.of(
			"rel", "CPF"
		);
	}
}
