package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment;

import java.util.List;

public class CustomSchedulePaymentsWithDayAndTwoAheadPayloadV5 extends AbstractCustomSchedulePaymentV5 {

	@Override
	protected List<Integer> getNumberOfDaysInTheFutureList() {
		return List.of(1,2);
	}
}
