package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.webhook.v1n3;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public abstract class AbstractPostWebhookOASValidatorV1n3 extends OpenApiValidator {
	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/webhook/v1n3/swagger-webhook-v1.3.0.yml";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected PayloadEnvKey getPayloadEnvKey() {
		return PayloadEnvKey.WEBHOOK_BODY_ENV_KEY;
	}
}
