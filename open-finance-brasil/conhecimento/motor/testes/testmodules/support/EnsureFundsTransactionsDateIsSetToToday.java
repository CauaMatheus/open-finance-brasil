package net.openid.conformance.openbanking_brasil.testmodules.support;


public class EnsureFundsTransactionsDateIsSetToToday extends EnsureTransactionsDateTimeIsSetToToday {

	@Override
	protected String getDateField() {
		return "transactionConversionDate";
	}

	@Override
	protected String getDateFormatter() {
		return "yyyy-MM-dd";
	}
}
