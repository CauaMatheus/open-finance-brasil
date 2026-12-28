package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.fvp;

import java.util.Map;

public class CreateFvpPatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmountNoLoggedUserId extends AbstractCreateFvpRiskSignalsPatchRecurringConsentsForEditionRequestBody {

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
