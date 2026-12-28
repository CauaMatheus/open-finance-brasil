package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class AddBookingDates5DaysAgo extends AbstractAddBookingDateParameters {
	@Override
	@PostEnvironment(strings = {"fromBookingDate","toBookingDate"})
	public Environment evaluate(Environment env) {
		log("Adding booking dates for the past 5 days");
		LocalDateTime currentDate = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
		String fromBookingDate = formatDateParam(currentDate.minusDays(5));
		String toBookingDate = formatDateParam(currentDate);

		addDatesToEnvironment(env,fromBookingDate,toBookingDate);
		log("Added booking dates for the past 5 days");

		return env;
	}
}
