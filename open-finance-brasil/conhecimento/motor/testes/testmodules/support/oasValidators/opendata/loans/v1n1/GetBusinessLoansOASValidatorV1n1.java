package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.loans.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetBusinessLoansOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-opendata-loans-v1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/business-loans";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
