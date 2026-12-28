package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

public class ExtractFiveLastPaymentIds extends AbstractExtractLastPaymentIds {

	@Override
	protected int amountOfPayments() {
		return 5;
	}
}
