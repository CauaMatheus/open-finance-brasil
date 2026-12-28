package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

public class ValidateQrdnConfigWithoutRemittance extends ValidateQrdnConfig {

	@Override
	protected boolean shouldCheckRemittanceAdvice() {
		return false;
	}
}
