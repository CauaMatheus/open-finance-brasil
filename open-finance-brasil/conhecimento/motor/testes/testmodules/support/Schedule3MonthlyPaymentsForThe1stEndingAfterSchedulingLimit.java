package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.monthly;

public class Schedule3MonthlyPaymentsForThe1stEndingAfterSchedulingLimit extends AbstractScheduleMonthlyPayment {

	@Override
	protected int getDayOfMonth() {
		return 1;
	}

	@Override
	protected int getNumberOfDaysToAddToCurrentDate() {
		return daysFromReferenceDate(getStartDateEndingAfterSchedulingLimit());
	}

	@Override
	protected int getQuantity() {
		return 3;
	}
}
