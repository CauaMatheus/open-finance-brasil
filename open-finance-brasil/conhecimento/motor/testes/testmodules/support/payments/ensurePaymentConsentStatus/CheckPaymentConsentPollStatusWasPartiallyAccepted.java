package net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus;


import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AbstractCheckPaymentPollStatus;
import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums.PaymentConsentStatusEnum;

import java.util.List;

public class CheckPaymentConsentPollStatusWasPartiallyAccepted extends AbstractCheckPaymentPollStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(PaymentConsentStatusEnum.PARTIALLY_ACCEPTED.toString());
	}
}
