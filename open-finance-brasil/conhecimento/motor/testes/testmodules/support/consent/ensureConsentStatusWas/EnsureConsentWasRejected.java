package net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas;

public class EnsureConsentWasRejected extends AbstractEnsureConsentStatusWas {

	@Override
	protected String getExpectedStatus() {
		return "REJECTED";
	}
}
