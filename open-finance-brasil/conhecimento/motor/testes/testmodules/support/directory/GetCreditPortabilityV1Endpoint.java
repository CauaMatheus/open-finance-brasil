package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetCreditPortabilityV1Endpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/credit-portability\\/v\\d+\\/portabilities)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "credit-portability";
	}

	@Override
	protected String getApiVersionRegex() {
		return  "^(1.[0-9].[0-9])$";
	}

	@Override
	protected boolean isResource() {
		return true;
	}
}

