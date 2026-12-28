package net.openid.conformance.openbanking_brasil.testmodules.support;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class EnsureTransactionsDateTimeIsNoFurtherAheadThan150Days extends ValidateTransactionsDateTime {

	@Override
	protected boolean isDateInvalid(LocalDate currentDate, LocalDate transactionDate) {

		long daysBetween = ChronoUnit.DAYS.between(currentDate, transactionDate);

		return daysBetween < 50 || daysBetween > 150;

	}

	@Override
	protected String getErrorMessage() {
		return "Transaction is older than 50 or 150 days in the future";
	}


}
