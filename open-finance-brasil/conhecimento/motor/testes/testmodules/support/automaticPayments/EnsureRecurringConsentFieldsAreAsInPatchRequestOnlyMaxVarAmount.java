package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

public class EnsureRecurringConsentFieldsAreAsInPatchRequestOnlyMaxVarAmount extends EnsureRecurringConsentFieldsAreAsInPatchRequest {

	@Override
	protected boolean validateExpirationDateTime() {
		return false;
	}
}
