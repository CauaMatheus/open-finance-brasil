package net.openid.conformance.openbanking_brasil.testmodules.support;

public class CheckOffersReservedBalances extends AbstractProductOfferedGate {

	@Override
	protected String getConfigField() {
		return "resource.offersReservedBalances";
	}

	@Override
	protected String getFieldLabel() {
		return "Accounts - Offers Reserved Balances";
	}
}