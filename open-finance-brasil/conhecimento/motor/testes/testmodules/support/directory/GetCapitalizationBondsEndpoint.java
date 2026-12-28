package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetCapitalizationBondsEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-capitalization\\/v\\d+\\/bonds)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-capitalization_bonds";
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

