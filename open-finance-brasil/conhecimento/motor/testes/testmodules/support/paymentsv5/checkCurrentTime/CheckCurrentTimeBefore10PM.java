package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.checkCurrentTime;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.checkCurrentTime.AbstractCheckCurrentTime;

import java.time.LocalTime;

public class CheckCurrentTimeBefore10PM extends AbstractCheckCurrentTime {

	@Override
	protected LocalTime getStartTime() {
		return LocalTime.of(0, 0);
	}

	@Override
	protected LocalTime getEndTime() {
		return LocalTime.of(22, 0);
	}
}
