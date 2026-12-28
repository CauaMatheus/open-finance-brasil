package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.SelectDICTCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.overridePaymentsInResources.OverridePaymentInResourcesWithWrongWeeklySchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule5WeeklyPaymentsForMondayStarting1DayInTheFuture;

public abstract class AbstractPaymentsApiRecurringPaymentsInvalidE2eidStartDateTestModule extends AbstractPaymentApiSchedulingUnhappyTestModule {

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(SelectDICTCodeLocalInstrument.class);
		callAndStopOnFailure(OverridePaymentInResourcesWithWrongWeeklySchedule.class);
	}

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new Schedule5WeeklyPaymentsForMondayStarting1DayInTheFuture();
	}
}
