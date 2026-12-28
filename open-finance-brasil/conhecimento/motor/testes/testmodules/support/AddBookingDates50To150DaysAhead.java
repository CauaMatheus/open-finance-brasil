package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class AddBookingDates50To150DaysAhead extends AbstractAddBookingDateParameters {
	@Override
	@PostEnvironment(strings = {"fromBookingDate","toBookingDate"})
	public Environment evaluate(Environment env) {
		log("Adding booking dates for the past 50-150 days");
		LocalDateTime currentDate = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
		String fromBookingDate = formatDateParam(currentDate.plusDays(50));
		String toBookingDate = formatDateParam(currentDate.plusDays(150));

		addDatesToEnvironment(env,fromBookingDate,toBookingDate);
		log("Added booking dates for the past 50-150 days");

		return env;
	}
}
