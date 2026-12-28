package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1n1;

public class GetCreditFixedIncomesTransactionsCurrentV1n1OASValidator extends AbstractCreditFixedIncomesTransactionsOASValidatorV1n1 {

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}

}
