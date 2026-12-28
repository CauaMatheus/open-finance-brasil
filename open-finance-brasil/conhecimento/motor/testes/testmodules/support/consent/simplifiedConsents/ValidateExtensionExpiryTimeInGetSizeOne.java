package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

public class ValidateExtensionExpiryTimeInGetSizeOne extends ValidateExtensionExpiryTimeInGetExtensionResponse{
	@Override
	protected int expectedResponseArraySize() {
		return 1;
	}
}
