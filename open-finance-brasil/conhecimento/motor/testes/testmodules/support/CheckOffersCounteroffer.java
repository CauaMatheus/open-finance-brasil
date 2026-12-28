package net.openid.conformance.openbanking_brasil.testmodules.support;

public class CheckOffersCounteroffer extends AbstractProductOfferedGate {

	@Override
	protected String getConfigField() {
		return "resource.offersCounteroffer";
	}

	@Override
	protected String getFieldLabel() {
		return "Credit Portability - Offers Counteroffer";
	}
}
