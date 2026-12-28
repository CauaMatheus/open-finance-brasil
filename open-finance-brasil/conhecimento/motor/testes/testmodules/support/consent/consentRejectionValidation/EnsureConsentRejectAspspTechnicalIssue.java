package net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation;

public class EnsureConsentRejectAspspTechnicalIssue extends AbstractConsentRejectionValidation {

	@Override
	protected String getRejectionReasonCode() {
		return "CONSENT_TECHNICAL_ISSUE";
	}

	@Override
	protected String getRejectedBy() {
		return "ASPSP";
	}
}
