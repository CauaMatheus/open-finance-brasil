package net.openid.conformance.openbanking_brasil.testmodules.support;


public class EnsureTransactionsDateIsSetToToday extends EnsureTransactionsDateTimeIsSetToToday {

	@Override
	protected String getDateField() {
		return "transactionDate";
	}

	@Override
	protected String getDateFormatter() {
		return "yyyy-MM-dd";
	}
}
