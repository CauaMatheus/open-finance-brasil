package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetExchangesOnlineRatesEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-exchange\\/v\\d+\\/online-rates)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-exchange_online-rates";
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

