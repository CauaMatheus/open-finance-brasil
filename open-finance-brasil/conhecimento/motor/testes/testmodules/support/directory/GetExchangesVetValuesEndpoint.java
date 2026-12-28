package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetExchangesVetValuesEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-exchange\\/v\\d+\\/vet-values)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-exchange_vet-values";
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

