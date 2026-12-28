package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.enums.ConsentPaymentPurposeEnum;

public class AddRecurrentScheduledPurposeToConsentRequest extends AbstractAddPurposeToConsentRequest {

	@Override
	protected ConsentPaymentPurposeEnum getPurpose() {
		return ConsentPaymentPurposeEnum.RECURRENT_SCHEDULED;
	}
}
