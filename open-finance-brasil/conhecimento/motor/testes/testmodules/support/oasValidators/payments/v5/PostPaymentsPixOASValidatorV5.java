package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class PostPaymentsPixOASValidatorV5 extends AbstractPaymentsPixOASValidatorV5 {

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected String getEndpointPath() {
		return "/pix/payments";
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonArray dataArray = body.getAsJsonArray("data");

		for (JsonElement element : dataArray) {
			if (element.isJsonObject()) {
				assertData(element.getAsJsonObject());
			}
		}
	}

	@Override
	protected void assertData(JsonObject data) {
		super.assertData(data);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"consentId",
			"authorisationFlow",
			"FIDO_FLOW"
		);
	}
}
