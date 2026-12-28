package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1;

import org.springframework.http.HttpMethod;

public class PostCreditPortabilityIdentificationPaymentOASValidatorV1 extends AbstractCreditPortabilityOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities/{portabilityId}/payment";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}
}
