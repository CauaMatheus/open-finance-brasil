package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1.GetCreditFixedIncomesBalancesV1OASValidator;

public class GetCreditFixedIncomesBalancesV1n1OASValidator extends GetCreditFixedIncomesBalancesV1OASValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/creditFixedIncomes/credit-fixed-incomes-v1.1.0.yml";
	}

}
