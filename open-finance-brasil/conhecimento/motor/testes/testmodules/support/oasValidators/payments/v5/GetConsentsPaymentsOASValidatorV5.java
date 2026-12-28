package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class GetConsentsPaymentsOASValidatorV5 extends OpenApiValidator {

	@Override
	protected PayloadEnvKey getPayloadEnvKey() {
		return PayloadEnvKey.FULL_CONSENT_RESPONSE_ENV_KEY;
	}

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/payments/payments-5.0.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/consents/{consentId}/pix/payments";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
