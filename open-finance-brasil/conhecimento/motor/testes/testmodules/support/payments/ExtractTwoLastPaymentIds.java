package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

public class ExtractTwoLastPaymentIds extends AbstractExtractLastPaymentIds {

	@Override
	protected int amountOfPayments() {
		return 2;
	}
}
