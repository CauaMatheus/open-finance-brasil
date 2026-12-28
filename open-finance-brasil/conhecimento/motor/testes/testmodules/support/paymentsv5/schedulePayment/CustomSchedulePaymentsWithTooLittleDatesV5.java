package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment;

import java.util.List;

public class CustomSchedulePaymentsWithTooLittleDatesV5 extends AbstractCustomSchedulePaymentV5 {

	@Override
	protected List<Integer> getNumberOfDaysInTheFutureList() {
		return List.of(1);
	}
}
