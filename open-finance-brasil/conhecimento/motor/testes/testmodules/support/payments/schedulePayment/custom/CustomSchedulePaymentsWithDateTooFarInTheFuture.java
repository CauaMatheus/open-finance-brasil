package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom;

import java.util.List;

public class CustomSchedulePaymentsWithDateTooFarInTheFuture extends AbstractCustomSchedulePayment {

	@Override
	protected List<Integer> getNumberOfDaysInTheFutureList() {
		log("Calculated the maximum allowed payment date as D + 2 calendar years",
			args("referenceDate", getReferenceDate().toString(), "maximumAllowedPaymentDate", getSchedulingLimitDate().toString(),
				"dateAfterMaximumAllowedPaymentDate", getSchedulingLimitDatePlusMargin().toString()));
		return List.of(100, daysFromReferenceDate(getSchedulingLimitDatePlusMargin()));
	}
}
