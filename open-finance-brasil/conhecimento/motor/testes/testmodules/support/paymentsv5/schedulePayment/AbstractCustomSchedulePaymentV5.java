package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.format.DateTimeFormatter;
import java.util.List;

public abstract class AbstractCustomSchedulePaymentV5 extends AbstractSchedulePayment {

	public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Override
	protected JsonObject createScheduleObject() {
		return new JsonObjectBuilder()
			.addField("custom.dates", getDates())
			.build();
	}

	protected abstract List<Integer> getNumberOfDaysInTheFutureList();

	protected JsonArray getDates() {
		JsonArray dates = new JsonArray();
		for (Integer numberOfDaysInTheFuture : getNumberOfDaysInTheFutureList()) {
			dates.add(getReferenceDate().plusDays(numberOfDaysInTheFuture).format(FORMATTER));
		}
		return dates;
	}
}
