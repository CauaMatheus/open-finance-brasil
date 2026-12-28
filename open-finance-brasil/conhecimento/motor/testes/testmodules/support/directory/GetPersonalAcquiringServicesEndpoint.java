package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPersonalAcquiringServicesEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-acquiring-services\\/v\\d+\\/personals)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-acquiring-services_personals";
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

