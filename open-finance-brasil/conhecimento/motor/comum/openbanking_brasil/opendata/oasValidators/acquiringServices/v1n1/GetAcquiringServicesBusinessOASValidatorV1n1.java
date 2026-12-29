package net.openid.conformance.openbanking_brasil.opendata.oasValidators.acquiringServices.v1n1;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

@ApiName("Business Acquiring Services V1")
public class GetAcquiringServicesBusinessOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/acquiringServices/swagger-acquiring-service-1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/businesses";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

}
