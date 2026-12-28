package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import org.springframework.http.HttpMethod;

public class PostPaymentsConsentOASValidatorV5 extends AbstractPaymentsConsentsOASValidatorV5 {

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected String getEndpointPath() {
		return "/consents";
	}
}
