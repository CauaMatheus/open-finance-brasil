package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


public class GetLoansWarrantiesV2n7OASValidator extends OpenApiValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/loans/loans-v2.7.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/contracts/{contractId}/warranties";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}


}
