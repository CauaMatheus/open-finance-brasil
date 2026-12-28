package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n02;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetTreasureTitleBalancesV1n02OASValidator extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/treasureTitles/treasure-titles-v1.0.2.yml";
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
