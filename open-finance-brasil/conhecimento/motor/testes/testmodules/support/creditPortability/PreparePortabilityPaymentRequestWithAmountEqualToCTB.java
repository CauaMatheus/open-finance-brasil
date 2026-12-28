package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityPaymentRequestWithAmountEqualToCTB extends AbstractPreparePortabilityPaymentRequest {

	@Override
	protected String calculatePaymentAmount(String contractOutstandingBalance) {
		if (contractOutstandingBalance == null) {
			throw new IllegalArgumentException("Contract outstanding balance cannot be null");
		}
		return contractOutstandingBalance;
	}
}
