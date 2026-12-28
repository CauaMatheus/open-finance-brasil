package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3;

import org.springframework.http.HttpMethod;

public class PostFidoRegistrationOASValidatorV2n3 extends AbstractEnrollmentsOASValidatorV2n3 {

	@Override
	protected String getEndpointPathSuffix() {
		return "/{enrollmentId}/fido-registration";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}
}
