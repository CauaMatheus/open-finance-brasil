package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class AddBookingDates20To30DaysAgo extends AbstractAddBookingDateParameters {
	@Override
	@PostEnvironment(strings = {"fromBookingDate","toBookingDate"})
	public Environment evaluate(Environment env) {
		log("Adding booking dates for the past 20-30 days");
		LocalDateTime currentDate = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
		String fromBookingDate = formatDateParam(currentDate.minusDays(30));
		String toBookingDate = formatDateParam(currentDate.minusDays(20));

		addDatesToEnvironment(env,fromBookingDate,toBookingDate);
		log("Added booking dates for the past 20-30 days");

		return env;
	}
}
