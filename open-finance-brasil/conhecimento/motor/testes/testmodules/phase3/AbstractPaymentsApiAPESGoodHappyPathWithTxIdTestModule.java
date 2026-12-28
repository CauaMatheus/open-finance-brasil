package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddTransactionIdentification;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertRandomConfiguredAmountIntoPaymentsAndPaymentsConsentsResources;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.InjectQRCodeWithRealEmailAndTransactionIdentificationIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodePixLocalInstrument;

public abstract class AbstractPaymentsApiAPESGoodHappyPathWithTxIdTestModule extends AbstractPaymentsApiAPXXTestModule {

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
		callAndStopOnFailure(InjectQRCodeWithRealEmailAndTransactionIdentificationIntoConfig.class);
		callAndStopOnFailure(AddTransactionIdentification.class);
	}
}
