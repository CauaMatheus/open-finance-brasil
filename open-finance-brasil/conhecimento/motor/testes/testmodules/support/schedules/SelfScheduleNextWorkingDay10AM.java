package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

public class SelfScheduleNextWorkingDay10AM extends ScheduleNextWorkingDay10AM {

	@Override
	protected boolean shouldSelfSchedule() {
		return true;
	}
}
