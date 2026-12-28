package net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus;


import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums.PaymentConsentStatusEnum;

public class EnsurePaymentConsentStatusWasPartiallyAccepted extends AbstractEnsurePaymentConsentStatusWas {

	@Override
	protected String getExpectedStatus() {
		return PaymentConsentStatusEnum.PARTIALLY_ACCEPTED.toString();
	}
}
