package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.AbstractGetBankFixedIncomesIdentificationOASValidator;

public class GetBankFixedIncomesIdentificationOASValidatorV1n1 extends AbstractGetBankFixedIncomesIdentificationOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/bank-fixed-incomes/bank-fixed-incomes-v1.1.0.yml";
	}
}
