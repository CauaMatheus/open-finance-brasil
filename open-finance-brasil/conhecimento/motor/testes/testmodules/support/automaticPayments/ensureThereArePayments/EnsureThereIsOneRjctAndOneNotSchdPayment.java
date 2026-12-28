package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsStatusEnum;

public class EnsureThereIsOneRjctAndOneNotSchdPayment extends AbstractEnsureThereIsOneRjctAndOneXPayment {

	@Override
	protected boolean isXStatus(RecurringPaymentsStatusEnum status) {
		return status != RecurringPaymentsStatusEnum.SCHD;
	}
}

