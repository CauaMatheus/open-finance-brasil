package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment;

import java.time.LocalDate;
import java.time.temporal.TemporalUnit;

public abstract class AbstractRecurringSchedulePayment extends AbstractSchedulePayment {

	protected abstract int getQuantity();

	protected abstract TemporalUnit getRecurrenceUnit();

	protected abstract LocalDate getFirstPaymentOnOrAfter(LocalDate date);

	protected LocalDate getStartDateEndingAfterSchedulingLimit() {
		LocalDate schedulingLimitDate = getSchedulingLimitDate();
		LocalDate lastPaymentDate = getFirstPaymentOnOrAfter(getSchedulingLimitDatePlusMargin());
		LocalDate startDate = lastPaymentDate.minus(getQuantity() - 1L, getRecurrenceUnit());

		if (startDate.isAfter(schedulingLimitDate)) {
			throw error("The calculated start date falls after the maximum allowed payment date",
				args("referenceDate", getReferenceDate().toString(), "maximumAllowedPaymentDate", schedulingLimitDate.toString(),
					"startDate", startDate.toString(), "lastPaymentDate", lastPaymentDate.toString(), "quantity", getQuantity()));
		}

		log("Calculated the maximum allowed payment date as D + 2 calendar years and a start date whose last scheduled payment occurs after it",
			args("referenceDate", getReferenceDate().toString(), "maximumAllowedPaymentDate", schedulingLimitDate.toString(),
				"startDate", startDate.toString(), "lastPaymentDate", lastPaymentDate.toString(), "quantity", getQuantity()));

		return startDate;
	}
}
