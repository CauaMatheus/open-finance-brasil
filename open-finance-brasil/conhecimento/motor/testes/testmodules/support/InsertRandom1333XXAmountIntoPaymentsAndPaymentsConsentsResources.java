package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.testmodule.Environment;

public class InsertRandom1333XXAmountIntoPaymentsAndPaymentsConsentsResources extends AbstractInsertRandomAmountIntoPaymentsAndPaymentsConsentsResources {

	private static final String BASE_AMOUNT = "1333";

	@Override
	protected String getBaseAmount(Environment env) {
		return BASE_AMOUNT;
	}
}
