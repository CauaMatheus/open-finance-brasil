package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

public class CreateExtensionRequestTimeDayPlus365 extends AbstractCreateConsentExtensionExpirationTime{
	@Override
	protected int getExtensionTimeInDays() {
		return 365;
	}

	@Override
	protected boolean saveConsentExtensionExpirationTime() {
		return false;
	}
}
