package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.client.CreatePaymentRequestEntityClaims;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AddTransactionIdentificationFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.CreatePaymentRequestEntityClaimsFromApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPDNCodeLocalInstrumentWithApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPDNCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectPaymentConsentWithApdnCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.ValidateApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveQrCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveTxId;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToSetInvalidTxIdLength;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiAPDNUnhappyPathTestModule extends AbstractPaymentsApiAPXXUnhappyPathTestModule {

	@Override
	protected void postAndValidatePayment() {
		executeTestStep("with invalid TxId length", EditPaymentsRequestBodyToSetInvalidTxIdLength.class);
		runConsentCreationAndFidoAuth();
		executeTestStep("missing TxId", EditPaymentsRequestBodyToRemoveTxId.class);
		runConsentCreationAndFidoAuth();
		executeTestStep("missing proxy", EditPaymentsRequestBodyToRemoveProxy.class);
		runConsentCreationAndFidoAuth();
		executeTestStep("missing qrCode", EditPaymentsRequestBodyToRemoveQrCode.class);
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.replace(FAPIBrazilCreatePaymentConsentRequest.class, condition(SelectPaymentConsentWithApdnCode.class));
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return super.getPixPaymentSequence()
			.replace(CreatePaymentRequestEntityClaims.class, condition(CreatePaymentRequestEntityClaimsFromApdnConfig.class));
	}

	@Override
	protected AbstractPaymentLocalInstrumentCondtion consentLocalInstrumentCondition() {
		return new SelectAPDNCodeLocalInstrumentWithApdnConfig();
	}

	@Override
	protected AbstractPixLocalInstrumentCondition paymentLocalInstrumentCondition() {
		return new SelectAPDNCodePixLocalInstrument();
	}

	@Override
	protected void configureQrCodeSpecificFields() {
		callAndStopOnFailure(AddTransactionIdentificationFromConfig.class);
		callAndStopOnFailure(ValidateApdnConfig.class);
	}

	protected void runConsentCreationAndFidoAuth() {
		postAndValidateConsent();
		postAndValidateSignOptions();
		makeRefreshTokenCall();
		postAndValidateConsentAuthorise();
		getConsentAfterConsentAuthorise();
	}
}
