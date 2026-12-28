package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * The Open Finance Brasil registration profile requires a server supporting FAPI-CIBA to publish the backchannel
 * authentication endpoint in mtls_endpoint_aliases. Which URL the CS then calls is decided elsewhere, by
 * {@code AddMTLSEndpointAliasesToEnvironment}.
 */
public class EnsureMtlsEndpointAliasesContainBackchannelAuthenticationEndpoint extends AbstractCondition {

	public static final String ALIASES_KEY = "mtls_endpoint_aliases";
	public static final String ENDPOINT_KEY = "backchannel_authentication_endpoint";

	@Override
	@PreEnvironment(required = "server")
	public Environment evaluate(Environment env) {
		JsonElement aliases = env.getElementFromObject("server", ALIASES_KEY);

		if (aliases == null) {
			throw error(ALIASES_KEY + " is missing from the discovery document, so " + ENDPOINT_KEY
					+ " is not published in it",
				args("expected", ENDPOINT_KEY));
		}

		if (!aliases.isJsonObject()) {
			throw error(ALIASES_KEY + " in the discovery document is not a JSON object",
				args("expected", ENDPOINT_KEY, "actual", aliases));
		}

		JsonObject aliasesObject = aliases.getAsJsonObject();
		JsonElement endpoint = aliasesObject.get(ENDPOINT_KEY);

		if (endpoint == null) {
			throw error(ALIASES_KEY + " does not carry " + ENDPOINT_KEY,
				args("expected", ENDPOINT_KEY, "actual", aliasesObject));
		}

		if (!endpoint.isJsonPrimitive() || !endpoint.getAsJsonPrimitive().isString()
			|| Strings.isNullOrEmpty(OIDFJSON.getString(endpoint))) {
			throw error(ENDPOINT_KEY + " in " + ALIASES_KEY + " is not a non-empty string",
				args("actual", endpoint));
		}

		logSuccess(ALIASES_KEY + " carries " + ENDPOINT_KEY, args(ENDPOINT_KEY, endpoint));
		return env;
	}
}
