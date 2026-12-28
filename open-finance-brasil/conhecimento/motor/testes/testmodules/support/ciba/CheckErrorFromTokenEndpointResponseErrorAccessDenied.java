package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.client.AbstractCheckErrorFromTokenEndpointResponseError;

public class CheckErrorFromTokenEndpointResponseErrorAccessDenied extends AbstractCheckErrorFromTokenEndpointResponseError {

	@Override
	protected String[] getExpectedError() {
		return new String[] { "access_denied" };
	}
}
