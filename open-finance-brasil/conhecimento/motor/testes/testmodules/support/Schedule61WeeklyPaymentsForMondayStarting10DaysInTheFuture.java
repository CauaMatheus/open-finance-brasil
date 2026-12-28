package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly;

public class Schedule61WeeklyPaymentsForMondayStarting10DaysInTheFuture extends AbstractScheduleWeeklyPayment {

	@Override
	protected DayOfWeekEnum getDayOfWeek() {
		return DayOfWeekEnum.SEGUNDA_FEIRA;
	}

	@Override
	protected int getNumberOfDaysToAddToCurrentDate() {
		return 10;
	}

	@Override
	protected int getQuantity() {
		return 61;
	}
}
