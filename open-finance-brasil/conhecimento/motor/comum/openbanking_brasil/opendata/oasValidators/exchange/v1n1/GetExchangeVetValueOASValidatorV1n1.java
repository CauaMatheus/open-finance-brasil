package net.openid.conformance.openbanking_brasil.opendata.oasValidators.exchange.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

@ApiName("Vet Value V1")
public class GetExchangeVetValueOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/exchange/swagger-exchange-1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/vet-values";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
