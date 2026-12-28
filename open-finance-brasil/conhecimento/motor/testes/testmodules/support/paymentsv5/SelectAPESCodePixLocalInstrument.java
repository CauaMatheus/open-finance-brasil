package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;

public class SelectAPESCodePixLocalInstrument extends AbstractPixLocalInstrumentCondition {

	@Override
	protected String getPixLocalInstrument() {
		return "APES";
	}
}
