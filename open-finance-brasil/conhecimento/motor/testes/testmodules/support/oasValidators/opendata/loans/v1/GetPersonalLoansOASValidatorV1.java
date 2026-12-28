package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.loans.v1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetPersonalLoansOASValidatorV1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-opendata-loans-v1.0.1.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/personal-loans";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
