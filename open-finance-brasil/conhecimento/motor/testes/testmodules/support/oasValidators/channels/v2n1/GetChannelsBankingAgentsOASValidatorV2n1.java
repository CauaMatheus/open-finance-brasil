package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


@ApiName("Get Banking Agents Channels V2")
public class GetChannelsBankingAgentsOASValidatorV2n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-channels-2.1.0.yaml";
	}

	@Override
	protected String getEndpointPath() {
		return "/banking-agents";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
