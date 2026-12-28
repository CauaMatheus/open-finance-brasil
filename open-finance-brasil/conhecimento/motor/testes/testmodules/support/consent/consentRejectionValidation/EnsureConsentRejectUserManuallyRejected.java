package net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation;

public class EnsureConsentRejectUserManuallyRejected extends AbstractConsentRejectionValidation {

	@Override
	protected String getRejectionReasonCode() {
		return "CUSTOMER_MANUALLY_REJECTED";
	}

	@Override
	protected String getRejectedBy() {
		return "USER";
	}
}
