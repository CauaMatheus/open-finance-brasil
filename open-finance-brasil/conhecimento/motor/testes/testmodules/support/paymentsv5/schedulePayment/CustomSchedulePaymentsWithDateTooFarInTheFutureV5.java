package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment;

import java.util.List;

public class CustomSchedulePaymentsWithDateTooFarInTheFutureV5 extends AbstractCustomSchedulePaymentV5 {

	@Override
	protected List<Integer> getNumberOfDaysInTheFutureList() {
		log("Calculated the maximum allowed payment date as D + 2 calendar years",
			args("referenceDate", getReferenceDate().toString(), "maximumAllowedPaymentDate", getSchedulingLimitDate().toString(),
				"dateAfterMaximumAllowedPaymentDate", getSchedulingLimitDatePlusMargin().toString()));
		return List.of(100, daysFromReferenceDate(getSchedulingLimitDatePlusMargin()));
	}
}
