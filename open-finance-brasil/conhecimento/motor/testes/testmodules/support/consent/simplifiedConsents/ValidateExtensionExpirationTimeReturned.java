package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

public class ValidateExtensionExpirationTimeReturned extends AbstractValidateConsentExpirationTimeReturned {
	@Override
	protected String getExpectedConsentExpirationTimeEnvKey() {
		return "consent_extension_expiration_time";
	}
}

