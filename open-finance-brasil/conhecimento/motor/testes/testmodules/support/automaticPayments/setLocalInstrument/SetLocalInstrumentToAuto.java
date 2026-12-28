package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setLocalInstrument;

public class SetLocalInstrumentToAuto extends AbstractSetLocalInstrument {

	@Override
	protected String localInstrument() {
		return "AUTO";
	}
}
