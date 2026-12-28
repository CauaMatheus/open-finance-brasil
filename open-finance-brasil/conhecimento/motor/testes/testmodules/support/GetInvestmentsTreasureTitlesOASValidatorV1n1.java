package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.treasureTitles.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

@ApiName("Investments Treasure Titles V1")
public class GetInvestmentsTreasureTitlesOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-investments-1.1.0.yaml";
	}

	@Override
	protected String getEndpointPath() {
		return "/treasure-titles";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
