package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v1;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

import java.util.List;


public class PostRecurringPixOASValidatorV1 extends OpenApiValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/automatic-payments/swagger-automatic-payments-1.0.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/pix/recurring-payments";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	private void assertData(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"recurringConsentId",
			"authorisationFlow",
			"FIDO_FLOW"
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"proxy",
			"localInstrument",
			List.of("INIC","DICT","QRDN","QRES")
		);
		assertField2IsNotPresentWhenField1HasValue1(
			data,
			"localInstrument",
			"MANU",
			"proxy"
		);
	}


}
