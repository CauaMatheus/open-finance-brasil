package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.monthly;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractRecurringSchedulePayment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Map;

public abstract class AbstractScheduleMonthlyPayment extends AbstractRecurringSchedulePayment {

	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Override
	protected JsonObject createScheduleObject() {
		return new JsonObjectBuilder()
			.addFields("monthly", Map.of(
				"dayOfMonth", getDayOfMonth(),
				"startDate", getStartDateStr(),
				"quantity", getQuantity()
			))
			.build();
	}

	protected String getStartDateStr() {
		return getReferenceDate().plusDays(getNumberOfDaysToAddToCurrentDate()).format(FORMATTER);
	}

	@Override
	protected TemporalUnit getRecurrenceUnit() {
		return ChronoUnit.MONTHS;
	}

	@Override
	protected LocalDate getFirstPaymentOnOrAfter(LocalDate date) {
		LocalDate paymentInSameMonth = date.withDayOfMonth(getDayOfMonth());
		return paymentInSameMonth.isBefore(date) ? paymentInSameMonth.plusMonths(1) : paymentInSameMonth;
	}

	protected abstract int getDayOfMonth();
	protected abstract int getNumberOfDaysToAddToCurrentDate();
}
