package net.openid.conformance.openbanking_brasil.specLoader.consents;

import com.google.common.base.Strings;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractBuildRequest;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractLoadSpecInEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.RequestBodyEditor;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticValueRegistry;
import net.openid.conformance.testmodule.Environment;

public class BuildPostConsentExtendsRequest extends AbstractBuildRequest {

	public static final String EXPIRATION_DATE_TIME_ENV_KEY = "consent_extension_expiration_time";

	private static final String BUSINESS_ENTITY_DOCUMENT = "data.businessEntity.document";

	@Override
	@PreEnvironment(required = AbstractLoadSpecInEnvironment.ENV_API_KEY, strings = EXPIRATION_DATE_TIME_ENV_KEY)
	@PostEnvironment(required = ENV_REQUEST_KEY)
	public Environment evaluate(Environment env) {
		return super.evaluate(env);
	}

	@Override
	protected String getApiName() {
		return AbstractLoadConsentsSpecInEnvironment.API_NAME;
	}

	@Override
	protected String getPath() {
		return "/consents/{consentId}/extends";
	}

	@Override
	protected String getMethod() {
		return "POST";
	}

	@Override
	protected SemanticValueRegistry semanticRegistry() {
		return SemanticValueRegistry.defaults();
	}

	@Override
	protected void customize(Environment env, RequestBodyEditor body) {
		String expirationDateTime = env.getString(EXPIRATION_DATE_TIME_ENV_KEY);
		if (!Strings.isNullOrEmpty(expirationDateTime)) {
			body.set("data.expirationDateTime", expirationDateTime);
		}

		String cnpj = SemanticType.CNPJ.configuredValue(env);
		if (cnpj != null) {
			body.set(BUSINESS_ENTITY_DOCUMENT + ".identification", cnpj);
			body.set(BUSINESS_ENTITY_DOCUMENT + ".rel", "CNPJ");
		}
	}
}
