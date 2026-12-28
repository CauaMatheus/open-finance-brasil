package net.openid.conformance.openbanking_brasil.testmodules.support;

import java.time.LocalDate;

public class EnsureTransactionsOrderedNewestToOldest extends ValidateTransactionsDateTime {

	private LocalDate previousDate = null;

	@Override
	protected boolean isDateInvalid(LocalDate currentDate, LocalDate transactionDate) {
		if (previousDate != null && transactionDate.isAfter(previousDate)) {
			return true;
		}
		previousDate = transactionDate;
		return false;

	}

	@Override
	protected String getErrorMessage() {
		return "Transactions are not ordered from newest to oldest";
	}

}
