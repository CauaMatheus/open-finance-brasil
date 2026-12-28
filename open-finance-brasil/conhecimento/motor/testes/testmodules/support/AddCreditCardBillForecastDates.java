package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AddCreditCardBillForecastDates extends AbstractCondition {

	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Override
	@PostEnvironment(strings = {"fromTransactionDate", "toTransactionDate", "fromDueDate", "toDueDate"})
	public Environment evaluate(Environment env) {
		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		String fromDate = currentDate.minusDays(7).format(FORMATTER);
		String toDate = currentDate.format(FORMATTER);

		env.putString("fromTransactionDate", fromDate);
		env.putString("toTransactionDate", toDate);
		env.putString("fromDueDate", fromDate);
		env.putString("toDueDate", toDate);

		logSuccess("Credit card bill forecast dates were added to the environment", Map.of(
			"fromTransactionDate", fromDate,
			"toTransactionDate", toDate,
			"fromDueDate", fromDate,
			"toDueDate", toDate
		));

		return env;
	}
}
