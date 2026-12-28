package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1;

import org.springframework.http.HttpMethod;

public class PostCreditPortabilitiesOASValidatorV1n1 extends AbstractCreditPortabilityOASValidatorV1n1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}
}
