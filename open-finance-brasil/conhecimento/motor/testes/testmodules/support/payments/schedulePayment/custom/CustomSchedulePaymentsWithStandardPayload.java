package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom;

import java.util.List;

public class CustomSchedulePaymentsWithStandardPayload extends AbstractCustomSchedulePayment {

	@Override
	protected List<Integer> getNumberOfDaysInTheFutureList() {
		return List.of(1, 7, 32, 129, 500);
	}
}
