package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.variableIncomes.v1n3;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetVariableIncomesBalancesV1n3OASValidator extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/variableIncome/variable-income-v1.3.0.yml";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/balances";
	}


}
