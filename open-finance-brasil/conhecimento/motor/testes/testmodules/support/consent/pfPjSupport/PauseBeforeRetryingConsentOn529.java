package net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport;

import net.openid.conformance.condition.common.AbstractWaitForSpecifiedSeconds;
import net.openid.conformance.testmodule.Environment;

public class PauseBeforeRetryingConsentOn529 extends AbstractWaitForSpecifiedSeconds {

	public static final int RETRY_PAUSE_SECONDS = 10;

	@Override
	protected long getExpectedWaitSeconds(Environment env) {
		Integer status = env.getInteger("consent_endpoint_response_full", "status");
		return (status != null && status == 529) ? RETRY_PAUSE_SECONDS : 0;
	}
}
