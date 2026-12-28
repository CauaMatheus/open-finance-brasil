package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Credit Card Accounts Transaction Current V2")
public class GetCreditCardAccountsTransactionsCurrentOASValidatorV2n4 extends AbstractGetCreditCardAccountsTransactionsOASValidatorV2n4 {
	@Override
	protected String getEndpointPath() {
		return "/accounts/{creditCardAccountId}/transactions-current";
	}
}
