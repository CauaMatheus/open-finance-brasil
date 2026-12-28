package net.openid.conformance.openbanking_brasil.testmodules.support;

public class EnsureDailyLimitSetTo1BRLIfPresent extends EnsureDailyLimitSetTo1BRL {

	@Override
	protected boolean variableIsOptional() {
		return true;
	}
}
