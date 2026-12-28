package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.variableIncomes.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

@ApiName("Investments Variable Incomes V1")
public class GetInvestmentsVariableIncomesOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-investments-1.1.0.yaml";
	}

	@Override
	protected String getEndpointPath() {
		return "/variable-incomes";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
