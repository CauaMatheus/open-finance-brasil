package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.setPaymentAmountTo;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AbstractSetAmount;

public class SetPaymentAmountTo1500BRLOnConsent extends AbstractSetAmount {

	@Override
	protected String getAmount() {
		return "1500.00";
	}

	@Override
	protected String getEnvKey() {
		return "brazilPaymentConsent";
	}
}