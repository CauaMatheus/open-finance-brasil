package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class GetPaymentsPixOASValidatorV5 extends AbstractPaymentsPixOASValidatorV5 {

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected String getEndpointPath() {
		return "/pix/payments/{paymentId}";
	}

	@Override
	protected void assertData(JsonObject data) {
		super.assertData(data);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"cancellation",
			"status",
			"CANC"
		);
	}
}
