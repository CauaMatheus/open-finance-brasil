package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPaymentV5Endpoint extends GetPaymentVXEndpoint {
	@Override
	protected String getApiVersionRegex() {
		return "^(5.[0-9].[0-9])$";
	}
}
