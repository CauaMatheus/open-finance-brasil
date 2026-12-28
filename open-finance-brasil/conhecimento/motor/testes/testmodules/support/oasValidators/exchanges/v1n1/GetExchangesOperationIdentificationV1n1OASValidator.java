package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetExchangesOperationIdentificationV1n1OASValidator extends OpenApiValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/exchanges/exchanges-v1.1.0-beta.1.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/operations/{operationId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	private void assertData(JsonObject data) {
		assertField1isRequiredWhenField2IsPresent(
			data,
			"intermediaryInstitutionName",
			"intermediaryInstitutionCnpjNumber"
		);
	}
}
