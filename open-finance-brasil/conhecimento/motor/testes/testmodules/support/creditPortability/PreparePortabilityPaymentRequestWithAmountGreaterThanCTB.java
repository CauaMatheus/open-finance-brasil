package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityPaymentRequestWithAmountGreaterThanCTB extends AbstractPreparePortabilityPaymentRequest {

	@Override
	protected String calculatePaymentAmount(String contractOutstandingBalance) {
		double balance = Double.parseDouble(contractOutstandingBalance);
		double modifiedAmount = balance + (balance * 0.1);
		return String.format("%.2f", modifiedAmount);
	}
}
