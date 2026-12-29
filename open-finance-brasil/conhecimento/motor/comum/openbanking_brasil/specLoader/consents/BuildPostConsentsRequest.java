package net.openid.conformance.openbanking_brasil.specLoader.consents;

import com.google.common.base.Strings;
import com.google.gson.JsonArray;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractBuildRequest;
import net.openid.conformance.openbanking_brasil.specLoader.RequestBodyEditor;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticValueRegistry;
import net.openid.conformance.testmodule.Environment;

/**
 * Builds the {@code POST /consents} body from whichever consents spec the module loaded.
 * <p>
 * {@code loggedUser} is required by the schema, so the vanilla pass materialises it and the semantic layer
 * fills the CPF. {@code businessEntity} is optional, so MANDATORY_ONLY drops it - it is restored here when a
 * CNPJ is configured, matching what every other phase 2 plan sends. {@code expirationDateTime} is deliberately
 * not set: it is {@code x-regulatory-required} rather than {@code required}, and
 * {@code FAPIBrazilAddExpirationToConsentRequest} adds it later in the same sequence.
 */
public class BuildPostConsentsRequest extends AbstractBuildRequest {

	/** Space separated permission list, the key every Brazil consent request already drives permissions from. */
	public static final String CONSENT_PERMISSIONS_ENV_KEY = "consent_permissions";

	private static final String BUSINESS_ENTITY_DOCUMENT = "data.businessEntity.document";

	@Override
	protected String getApiName() {
		return AbstractLoadConsentsSpecInEnvironment.API_NAME;
	}

	@Override
	protected String getPath() {
		return "/consents";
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
		body.set("data.permissions", requestedPermissions(env));

		String cnpj = SemanticType.CNPJ.configuredValue(env);
		if (cnpj != null) {
			body.set(BUSINESS_ENTITY_DOCUMENT + ".identification", cnpj);
			body.set(BUSINESS_ENTITY_DOCUMENT + ".rel", "CNPJ");
		}
	}

	private JsonArray requestedPermissions(Environment env) {
		String configured = env.getString(CONSENT_PERMISSIONS_ENV_KEY);

		if (Strings.isNullOrEmpty(configured) || configured.isBlank()) {
			throw error("No requested permissions found - set the permissions before running this builder",
				args("env_key", CONSENT_PERMISSIONS_ENV_KEY));
		}

		JsonArray permissions = new JsonArray();
		for (String permission : configured.trim().split("\\s+")) {
			permissions.add(permission);
		}
		return permissions;
	}
}
