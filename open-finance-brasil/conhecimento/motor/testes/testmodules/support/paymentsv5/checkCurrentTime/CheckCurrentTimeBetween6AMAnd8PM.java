package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.checkCurrentTime;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.checkCurrentTime.AbstractCheckCurrentTime;

import java.time.LocalTime;

public class CheckCurrentTimeBetween6AMAnd8PM extends AbstractCheckCurrentTime {

	@Override
	protected LocalTime getStartTime() {
		return LocalTime.of(6, 0);
	}

	@Override
	protected LocalTime getEndTime() {
		return LocalTime.of(20, 0);
	}
}