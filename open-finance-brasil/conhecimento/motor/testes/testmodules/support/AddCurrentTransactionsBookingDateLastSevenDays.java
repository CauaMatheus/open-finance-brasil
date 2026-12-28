package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class AddCurrentTransactionsBookingDateLastSevenDays extends AbstractAddBookingDateParameters {
	@Override
	@PreEnvironment(strings = "accountId")
	@PostEnvironment(strings = {"fromBookingDate","toBookingDate"})
	public Environment evaluate(Environment env) {
		LocalDateTime currentDate = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
		String fromBookingDate = formatDateParam(currentDate.minusDays(6));
		String toBookingDate = formatDateParam(currentDate);

		addBookingDateParamsToAccountsEndpoint(env, fromBookingDate,toBookingDate,"/accounts/%s/transactions-current?fromBookingDate=%s&toBookingDate=%s");

		return super.evaluate(env);
	}
}
