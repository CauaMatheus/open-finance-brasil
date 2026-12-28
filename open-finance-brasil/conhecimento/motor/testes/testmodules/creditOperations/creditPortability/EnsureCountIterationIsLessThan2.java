package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

public class EnsureCountIterationIsLessThan2 extends EnsureCountIterationIsLessThanX {

	@Override
	protected int getMaxValue() {
		return 2;
	}
}
