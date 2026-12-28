package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPaymentConsentsV5Endpoint extends GetPaymentConsentsVXEndpoint {
	@Override
	protected String getApiVersionRegex() {
		return "^(5.[0-9].[0-9])$";
	}
}
