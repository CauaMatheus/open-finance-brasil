package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily;

public class Schedule5DailyPaymentsEndingAfterSchedulingLimit extends AbstractScheduleDailyPayment {

	@Override
	protected int getNumberOfDaysToAddToCurrentDate() {
		return daysFromReferenceDate(getStartDateEndingAfterSchedulingLimit());
	}

	@Override
	protected int getQuantity() {
		return 5;
	}
}
