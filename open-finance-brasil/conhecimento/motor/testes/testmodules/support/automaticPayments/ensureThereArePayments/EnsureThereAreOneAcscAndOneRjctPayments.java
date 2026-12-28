package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsStatusEnum;

public class EnsureThereAreOneAcscAndOneRjctPayments extends AbstractEnsureThereIsOneRjctAndOneXPayment {

	@Override
	protected boolean isXStatus(RecurringPaymentsStatusEnum status) {
		return status == RecurringPaymentsStatusEnum.ACSC;
	}

	@Override
	protected String getXStatusText() {
		return "should be ACSC";
	}
}
