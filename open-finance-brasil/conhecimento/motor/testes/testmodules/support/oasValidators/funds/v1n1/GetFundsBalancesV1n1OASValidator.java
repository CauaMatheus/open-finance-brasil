package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetFundsBalancesV1n1OASValidator extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/funds/funds-v1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/balances";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
