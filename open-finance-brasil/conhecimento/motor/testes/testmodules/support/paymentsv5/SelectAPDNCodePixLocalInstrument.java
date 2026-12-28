package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;

public class SelectAPDNCodePixLocalInstrument extends AbstractPixLocalInstrumentCondition {

	@Override
	protected String getPixLocalInstrument() {
		return "APDN";
	}
}
