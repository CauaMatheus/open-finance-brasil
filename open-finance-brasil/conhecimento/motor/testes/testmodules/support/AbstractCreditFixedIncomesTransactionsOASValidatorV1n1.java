package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.AbstractCreditFixedIncomesTransactionsOASValidator;

public abstract class AbstractCreditFixedIncomesTransactionsOASValidatorV1n1 extends AbstractCreditFixedIncomesTransactionsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/creditFixedIncomes/credit-fixed-incomes-v1.1.0.yml";
	}
}
