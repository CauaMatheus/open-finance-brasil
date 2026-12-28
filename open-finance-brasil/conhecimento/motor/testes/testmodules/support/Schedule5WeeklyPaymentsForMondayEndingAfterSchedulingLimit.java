package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly;

public class Schedule5WeeklyPaymentsForMondayEndingAfterSchedulingLimit extends AbstractScheduleWeeklyPayment {

	@Override
	protected DayOfWeekEnum getDayOfWeek() {
		return DayOfWeekEnum.SEGUNDA_FEIRA;
	}

	@Override
	protected int getNumberOfDaysToAddToCurrentDate() {
		return daysFromReferenceDate(getStartDateEndingAfterSchedulingLimit());
	}

	@Override
	protected int getQuantity() {
		return 5;
	}
}
