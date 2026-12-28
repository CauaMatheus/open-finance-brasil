package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2;

public class GetCreditCardAccountsBillsTransactionsOASValidatorV2n4 extends AbstractGetCreditCardAccountsTransactionsOASValidatorV2n4 {

	@Override
	protected String getEndpointPath() {
		return "/accounts/{creditCardAccountId}/bills/{billId}/transactions";
	}


}
