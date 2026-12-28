package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n3;

public class GetVariableIncomesTransactionsCurrentV1n3OASValidator extends AbstractVariableIncomesTransactionsOASValidatorV1n3 {

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}


}
