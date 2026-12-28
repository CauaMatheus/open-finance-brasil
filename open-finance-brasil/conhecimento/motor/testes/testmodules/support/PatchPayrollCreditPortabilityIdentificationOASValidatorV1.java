package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PatchPayrollCreditPortabilityIdentificationOASValidatorV1 extends AbstractPayrollCreditPortabilityOASValidatorV1 {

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
			List.of("OUTROS", "RESERVA_DA_MARGEM"));
	}
}
