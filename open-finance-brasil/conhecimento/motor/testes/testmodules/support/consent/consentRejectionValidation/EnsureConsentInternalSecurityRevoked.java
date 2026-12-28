package net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation;

public class EnsureConsentInternalSecurityRevoked extends EnsureConsentAspspRevoked {

	@Override
	protected String getRejectionReasonCode() {
		return "INTERNAL_SECURITY_REASON";
	}

	@Override
	protected String getRejectedBy() {
		return "ASPSP";
	}

}
