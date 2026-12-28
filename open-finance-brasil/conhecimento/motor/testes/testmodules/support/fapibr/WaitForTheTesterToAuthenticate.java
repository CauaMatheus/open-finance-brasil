package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.common.AbstractWaitForSpecifiedSeconds;
import net.openid.conformance.testmodule.Environment;

public class WaitForTheTesterToAuthenticate extends AbstractWaitForSpecifiedSeconds {

	public static final long WINDOW_SECONDS = 90;

	@Override
	protected long getExpectedWaitSeconds(Environment env) {
		return WINDOW_SECONDS;
	}
}
