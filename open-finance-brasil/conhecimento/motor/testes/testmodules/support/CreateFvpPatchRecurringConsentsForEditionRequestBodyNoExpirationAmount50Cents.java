package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.fvp;

public class CreateFvpPatchRecurringConsentsForEditionRequestBodyNoExpirationAmount50Cents extends AbstractCreateFvpRiskSignalsPatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		return null;
	}

	@Override
	protected String getMaxVariableAmount() {
		return "0.50";
	}
}
