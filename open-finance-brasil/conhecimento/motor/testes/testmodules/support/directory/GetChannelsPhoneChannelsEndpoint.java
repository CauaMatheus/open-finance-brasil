package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetChannelsPhoneChannelsEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/channels\\/v\\d+\\/phone-channels)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "channels";
	}

	@Override
	protected String getApiVersionRegex() {
		return "^(2.[0-9].[0-9])$";
	}

	@Override
	protected boolean isResource() {
		return true;
	}
}
