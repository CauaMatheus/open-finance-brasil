package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPensionRiskCoveragesEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-pension\\/v\\d+\\/risk-coverages)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-pension_risk-coverages";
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

