package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPersonalAccountsEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-accounts\\/v\\d+\\/personal-accounts)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-accounts";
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

