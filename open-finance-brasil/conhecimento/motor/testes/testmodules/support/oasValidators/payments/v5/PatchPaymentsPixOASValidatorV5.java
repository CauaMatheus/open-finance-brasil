package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import org.springframework.http.HttpMethod;

public class PatchPaymentsPixOASValidatorV5 extends AbstractPaymentsPixOASValidatorV5 {

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	protected String getEndpointPath() {
		return "/pix/payments/{paymentId}";
	}
}
