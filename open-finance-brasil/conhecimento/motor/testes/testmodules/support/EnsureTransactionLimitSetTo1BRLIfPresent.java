package net.openid.conformance.openbanking_brasil.testmodules.support;

public class EnsureTransactionLimitSetTo1BRLIfPresent extends EnsureTransactionLimitSetTo1BRL {

	@Override
	protected boolean variableIsOptional() {
		return true;
	}
}
