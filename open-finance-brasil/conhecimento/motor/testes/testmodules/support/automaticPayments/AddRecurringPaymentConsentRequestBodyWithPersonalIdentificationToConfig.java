package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

public class AddRecurringPaymentConsentRequestBodyWithPersonalIdentificationToConfig extends AddRecurringPaymentConsentRequestBodyToConfig {

	@Override
	protected boolean enableBusinessIdentification() {
		return false;
	}
}
