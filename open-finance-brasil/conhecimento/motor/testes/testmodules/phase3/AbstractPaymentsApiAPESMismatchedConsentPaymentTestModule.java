package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertRandomConfiguredAmountIntoPaymentsAndPaymentsConsentsResources;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.InjectQRCodeWithRealEmailIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodePixLocalInstrument;

public abstract class AbstractPaymentsApiAPESMismatchedConsentPaymentTestModule extends AbstractPaymentsApiAPXXMismatchedConsentPaymentTestModule {

	@Override
	protected AbstractPaymentLocalInstrumentCondtion consentLocalInstrumentCondition() {
		return new SelectAPESCodeLocalInstrument();
	}

	@Override
	protected AbstractPixLocalInstrumentCondition paymentLocalInstrumentCondition() {
		return new SelectAPESCodePixLocalInstrument();
	}

	@Override
	protected void configureQrCodeSpecificFields() {
		callAndStopOnFailure(InsertRandomConfiguredAmountIntoPaymentsAndPaymentsConsentsResources.class);
		callAndStopOnFailure(InjectQRCodeWithRealEmailIntoConfig.class);
	}
}
