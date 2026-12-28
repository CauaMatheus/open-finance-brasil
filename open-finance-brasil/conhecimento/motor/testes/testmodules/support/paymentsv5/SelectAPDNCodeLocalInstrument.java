package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;

public class SelectAPDNCodeLocalInstrument extends AbstractPaymentLocalInstrumentCondtion {

	@Override
	protected String getLocalInstrument() {
		return "APDN";
	}
}
