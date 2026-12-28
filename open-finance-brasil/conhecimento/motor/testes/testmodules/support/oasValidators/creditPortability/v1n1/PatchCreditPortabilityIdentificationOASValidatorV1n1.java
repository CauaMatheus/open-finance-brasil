package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class PatchCreditPortabilityIdentificationOASValidatorV1n1 extends AbstractCreditPortabilityOASValidatorV1n1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities/{portabilityId}/cancel";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	protected void assertData(JsonObject data) {
		JsonObject reason = data.getAsJsonObject("reason");

		assertField1IsRequiredWhenField2HasValue2(reason,
			"typeAdditionalInfo",
			"type",
			"OUTROS");
	}
}
