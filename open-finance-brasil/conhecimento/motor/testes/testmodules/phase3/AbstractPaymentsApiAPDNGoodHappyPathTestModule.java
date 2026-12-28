package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.client.CreatePaymentRequestEntityClaims;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AddTransactionIdentificationFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.CreatePaymentRequestEntityClaimsFromApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPDNCodeLocalInstrumentWithApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectAPDNCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.SelectPaymentConsentWithApdnCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.ValidateApdnConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToApdnConsentRequest;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiAPDNGoodHappyPathTestModule extends AbstractPaymentsApiAPXXTestModule {

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.replace(FAPIBrazilCreatePaymentConsentRequest.class, condition(SelectPaymentConsentWithApdnCode.class));
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(AddImmediatePurposeToApdnConsentRequest.class);
		callAndStopOnFailure(consentLocalInstrumentCondition().getClass());
		callAndStopOnFailure(paymentLocalInstrumentCondition().getClass());
		configureQrCodeSpecificFields();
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
}
