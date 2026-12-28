package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule5DailyPaymentsStarting1DayInTheFuture;

public abstract class AbstractPaymentsApiRecurringPaymentsDailyCoreTestModule extends AbstractPaymentApiSchedulingTestModule {

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new Schedule5DailyPaymentsStarting1DayInTheFuture();
	}

	@Override
	protected void configureDictInfo() {
		// This space intentionally left blank
	}

	@Override
	protected void runRepeatSequence() {
		runInBlock("Create new client_credentials token to continue test", () -> {
			call(callTokenEndpointShortVersion());
		});
		super.runRepeatSequence();
	}

}
