package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.custom.CustomSchedulePaymentsWithStandardPayload;

public abstract class AbstractPaymentsApiRecurringPaymentsCustomCoreTestModule extends AbstractPaymentApiSchedulingTestModule {

	@Override
	protected void configureDictInfo() {}

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new CustomSchedulePaymentsWithStandardPayload();
	}

	@Override
	protected void runRepeatSequence() {
		runInBlock("Create new client_credentials token to continue test", () -> {
			call(callTokenEndpointShortVersion());
		});
		super.runRepeatSequence();
	}

}
