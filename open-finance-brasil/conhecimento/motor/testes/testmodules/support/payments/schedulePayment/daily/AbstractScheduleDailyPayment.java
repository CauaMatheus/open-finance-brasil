package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractRecurringSchedulePayment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Map;

public abstract class AbstractScheduleDailyPayment extends AbstractRecurringSchedulePayment {

	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Override
	protected JsonObject createScheduleObject() {
		return new JsonObjectBuilder()
			.addFields("daily", Map.of("startDate", getStartDateStr(), "quantity", getQuantity()))
			.build();
	}

	protected String getStartDateStr() {
		return getReferenceDate().plusDays(getNumberOfDaysToAddToCurrentDate()).format(FORMATTER);
	}

	@Override
	protected TemporalUnit getRecurrenceUnit() {
		return ChronoUnit.DAYS;
	}

	@Override
	protected LocalDate getFirstPaymentOnOrAfter(LocalDate date) {
		return date;
	}

	protected abstract int getNumberOfDaysToAddToCurrentDate();
}
