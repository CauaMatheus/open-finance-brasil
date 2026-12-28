package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1.AbstractFundsTransactionsOASValidator;

public class GetFundsTransactionsCurrentV1n1OASValidator extends AbstractFundsTransactionsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/funds/funds-v1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}
}
