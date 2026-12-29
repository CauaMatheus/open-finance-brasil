package net.openid.conformance.openbanking_brasil.specLoader.consents;

import net.openid.conformance.openbanking_brasil.specLoader.AbstractLoadSpecInEnvironment;

public abstract class AbstractLoadConsentsSpecInEnvironment extends AbstractLoadSpecInEnvironment {

	public static final String API_NAME = "consents";

	@Override
	protected String getApiName() {
		return API_NAME;
	}
}
