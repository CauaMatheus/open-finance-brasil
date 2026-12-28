package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.weekly.Schedule5WeeklyPaymentsForMondayStarting1DayInTheFuture;

public abstract class AbstractPaymentsApiRecurringPaymentsWeeklyCoreTestModule extends AbstractPaymentApiSchedulingTestModule {

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new Schedule5WeeklyPaymentsForMondayStarting1DayInTheFuture();
	}

	@Override
	protected void configureDictInfo(){
		// Not necessary in this test.
	}

	@Override
	protected void runRepeatSequence() {
		runInBlock("Create new client_credentials token to continue test", () -> {
			call(callTokenEndpointShortVersion());
		});
		super.runRepeatSequence();
	}

}
