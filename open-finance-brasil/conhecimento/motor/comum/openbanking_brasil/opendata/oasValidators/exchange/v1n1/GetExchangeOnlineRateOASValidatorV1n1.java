package net.openid.conformance.openbanking_brasil.opendata.oasValidators.exchange.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

@ApiName("Online Rate V1")
public class GetExchangeOnlineRateOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/exchange/swagger-exchange-1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/online-rates";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
