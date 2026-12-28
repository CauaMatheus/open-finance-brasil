package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

public class SelfSchedule2MinutesPortability extends Schedule2MinutesPortability {

	@Override
	protected boolean shouldSelfSchedule() {
		return true;
	}
}
