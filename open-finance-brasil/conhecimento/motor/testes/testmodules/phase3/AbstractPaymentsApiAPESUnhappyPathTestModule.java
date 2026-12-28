package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddTransactionIdentification;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertRandomConfiguredAmountIntoPaymentsAndPaymentsConsentsResources;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.LoadPaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SavePaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201Or422;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.InjectQRCodeWithRealEmailWithoutTxIdIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsNrj.SetConsentIdInPaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.InjectQRCodeWithRealEmailAndTransactionIdentificationIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPESCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveQrCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToSetInvalidTxIdLength;

public abstract class AbstractPaymentsApiAPESUnhappyPathTestModule extends AbstractPaymentsApiAPXXUnhappyPathTestModule {

	@Override
	protected void postAndValidatePayment() {
		callAndStopOnFailure(SavePaymentsRequestBody.class);

		executeTestStep("missing qrCode", EditPaymentsRequestBodyToRemoveQrCode.class);
		runConsentCreationAndFidoAuth();

		callAndStopOnFailure(LoadPaymentsRequestBody.class);
		executeTestStep("missing proxy", EditPaymentsRequestBodyToRemoveProxy.class);
		runConsentCreationAndFidoAuth();

		callAndStopOnFailure(LoadPaymentsRequestBody.class);
		executeTestStep("with invalid TxId length", EditPaymentsRequestBodyToSetInvalidTxIdLength.class);
		runConsentCreationAndFidoAuth();

		callAndStopOnFailure(LoadPaymentsRequestBody.class);
		callAndStopOnFailure(InjectQRCodeWithRealEmailWithoutTxIdIntoConfig.class);
		runConsentCreationAndFidoAuth();
		userAuthorisationCodeAccessToken();
		runInBlock(currentClientString() + "Call pix/payments endpoint missing TxId in the qrCode", () -> {
			callAndStopOnFailure(SetConsentIdInPaymentsRequestBody.class);
			call(getPixPaymentSequence()
				.replace(EnsureResourceResponseCodeWas201.class, condition(EnsureResourceResponseCodeWas201Or422.class)));
		});
		runInBlock(currentClientString() + "Validate response", this::validatePaymentsResponse);
	}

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

	protected void runConsentCreationAndFidoAuth() {
		postAndValidateConsent();
		postAndValidateSignOptions();
		makeRefreshTokenCall();
		postAndValidateConsentAuthorise();
		getConsentAfterConsentAuthorise();
	}
}
