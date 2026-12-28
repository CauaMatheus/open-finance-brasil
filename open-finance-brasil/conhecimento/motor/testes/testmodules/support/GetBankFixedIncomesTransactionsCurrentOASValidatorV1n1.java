package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1;

public class GetBankFixedIncomesTransactionsCurrentOASValidatorV1n1 extends AbstractBankFixedIncomesTransactionsOASValidatorV1n1 {

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}

}
