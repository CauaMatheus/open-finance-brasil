package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPersonalInsuranceEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-insurance\\/v\\d+\\/personals)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-insurance_personals";
	}

	@Override
	protected String getApiVersionRegex() {
		return  "^(2.[0-9].[0-9])$";
	}

	@Override
	protected boolean isResource() {
		return true;
	}
}

