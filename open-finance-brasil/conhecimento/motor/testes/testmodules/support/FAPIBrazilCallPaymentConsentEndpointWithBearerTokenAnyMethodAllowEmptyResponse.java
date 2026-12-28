package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

public class FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse extends FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod {

	@Override
	protected Environment handleClientResponse(Environment env, JsonObject responseCode, String responseBody, JsonObject responseHeaders, JsonObject fullResponse) {
		env.putObject("consent_endpoint_response_full", fullResponse);

		env.putObject("resource_endpoint_response_headers", responseHeaders);

		logSuccess("Payment consent endpoint response", fullResponse);
		return env;
	}
}
