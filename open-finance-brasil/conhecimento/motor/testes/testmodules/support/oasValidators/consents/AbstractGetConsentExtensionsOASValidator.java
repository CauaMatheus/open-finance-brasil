package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public abstract class AbstractGetConsentExtensionsOASValidator extends OpenApiValidator {

	@Override
	protected String getEndpointPath() {
		return "/consents/{consentId}/extensions";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected PayloadEnvKey getPayloadEnvKey() {
		return PayloadEnvKey.FULL_CONSENT_RESPONSE_ENV_KEY;
	}
}
