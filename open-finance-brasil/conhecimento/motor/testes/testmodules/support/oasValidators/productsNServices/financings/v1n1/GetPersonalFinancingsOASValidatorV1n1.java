package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.productsNServices.financings.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


@ApiName("ProductsNServices Personal Financings V1.1.0")
public class GetPersonalFinancingsOASValidatorV1n1 extends OpenApiValidator {
	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-opendata-financings-1.1.0.yaml";
	}

	@Override
	protected String getEndpointPath() {
		return "/personal-financings";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
