package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1;

public class GetAccountTransactionsCurrentOASValidatorV2n5n1 extends AbstractGetTransactionsOASValidatorV2n5n1 {
	@Override
	protected String getEndpointPath() {
		return "/accounts/{accountId}/transactions-current";
	}
}