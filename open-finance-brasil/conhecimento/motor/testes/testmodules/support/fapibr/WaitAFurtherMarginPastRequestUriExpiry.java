package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import net.openid.conformance.condition.common.AbstractWaitForSpecifiedSeconds;
import net.openid.conformance.testmodule.Environment;

public class WaitAFurtherMarginPastRequestUriExpiry extends AbstractWaitForSpecifiedSeconds {

	@Override
	protected long getExpectedWaitSeconds(Environment env) {
		return WaitUntilShortlyBeforeRequestUriExpiry.MARGIN_SECONDS * 2;
	}
}
