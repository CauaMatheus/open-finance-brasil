package net.openid.conformance.openbanking_brasil.testmodules.support;


public class AddPaymentConsentRequestBodyToConfig1BRL extends AddPaymentConsentRequestBodyToConfig {

	@Override
	protected boolean shouldEnforcePaymentAmount1BRL() {
		return true;
	}
}
