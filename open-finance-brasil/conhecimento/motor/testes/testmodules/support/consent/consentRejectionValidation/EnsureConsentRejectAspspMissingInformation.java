package net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation;

public class EnsureConsentRejectAspspMissingInformation extends AbstractConsentRejectionValidation {

	@Override
	protected String getRejectionReasonCode() {
		return "CONSENT_MISSING_INFORMATION";
	}

	@Override
	protected String getRejectedBy() {
		return "ASPSP";
	}
}
