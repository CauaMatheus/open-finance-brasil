package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetBusinessLoansEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/products-services\\/v\\d+\\/business-loans)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "products-services";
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

