package net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3;

import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractBuildRequest;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractCopyBuiltRequestBodyToEnvObject;
import net.openid.conformance.testmodule.Environment;

public class CopyBuiltRequestBodyToConsentEndpointRequest extends AbstractCopyBuiltRequestBodyToEnvObject {

	public static final String CONSENT_ENDPOINT_REQUEST_ENV_KEY = "consent_endpoint_request";

	@Override
	protected String getTargetEnvKey() {
		return CONSENT_ENDPOINT_REQUEST_ENV_KEY;
	}

	@Override
	@PreEnvironment(required = AbstractBuildRequest.ENV_REQUEST_KEY)
	@PostEnvironment(required = CONSENT_ENDPOINT_REQUEST_ENV_KEY)
	public Environment evaluate(Environment env) {
		return super.evaluate(env);
	}
}
