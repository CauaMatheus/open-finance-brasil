package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily;

public class Schedule60DailyPaymentsStarting1DayInTheFuture extends AbstractScheduleDailyPayment {

	@Override
	protected int getNumberOfDaysToAddToCurrentDate() {
		return 1;
	}

	@Override
	protected int getQuantity() {
		return 60;
	}
}
