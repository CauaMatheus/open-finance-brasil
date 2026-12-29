package net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3;

import net.openid.conformance.openbanking_brasil.specLoader.AbstractLoadSpecInEnvironment;

public class LoadConsentsV3n3SpecInEnvironment extends AbstractLoadSpecInEnvironment {

	public static final String API_NAME = "consents";

	@Override
	protected String getSpecResourcePath() {
		return "swagger/openBanking/consents/swagger-consents-3.3.1.yml";
	}

	@Override
	protected String getApiName() {
		return API_NAME;
	}
}
