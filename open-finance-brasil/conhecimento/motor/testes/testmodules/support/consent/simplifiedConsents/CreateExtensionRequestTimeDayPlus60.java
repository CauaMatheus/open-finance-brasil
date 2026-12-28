package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

public class CreateExtensionRequestTimeDayPlus60 extends AbstractCreateConsentExtensionExpirationTime{
	@Override
	protected int getExtensionTimeInDays() {
		return 60;
	}

	@Override
	protected boolean saveConsentExtensionExpirationTime() {
		return false;
	}
}
