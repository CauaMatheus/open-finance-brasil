package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

public class ValidateConsents422RefreshTokenJwt extends AbstractValidateConsent422ErrorCode{
	@Override
	protected String getErrorCode() {
		return "REFRESH_TOKEN_JWT";
	}
}
