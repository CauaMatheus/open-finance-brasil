package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * The CS signs the backchannel authentication request with PS256, the only JWS algorithm the Open Finance Brasil
 * security profile allows, so the server has to advertise it. Other algorithms alongside it are not judged here.
 */
public class EnsureCibaRequestSigningAlgValuesSupportedContainsPS256 extends AbstractCondition {

	public static final String METADATA_KEY = "backchannel_authentication_request_signing_alg_values_supported";

	private static final String EXPECTED_ALG = EnsureClientSigningKeyAlgMatchesCibaRequestSigningAlg.CIBA_REQUEST_SIGNING_ALG;

	@Override
	@PreEnvironment(required = "server")
	public Environment evaluate(Environment env) {
		JsonElement advertised = env.getElementFromObject("server", METADATA_KEY);

		if (advertised == null) {
			throw error(METADATA_KEY + " is missing from the discovery document, so the authorisation server does not "
					+ "advertise " + EXPECTED_ALG + " for the backchannel authentication request",
				args("expected", EXPECTED_ALG));
		}

		if (!advertised.isJsonArray()) {
			throw error(METADATA_KEY + " in the discovery document is not an array",
				args("expected", EXPECTED_ALG, "actual", advertised));
		}

		JsonArray algs = advertised.getAsJsonArray();
		for (JsonElement alg : algs) {
			if (alg.isJsonPrimitive() && alg.getAsJsonPrimitive().isString() && EXPECTED_ALG.equals(OIDFJSON.getString(alg))) {
				logSuccess(METADATA_KEY + " contains " + EXPECTED_ALG, args("actual", algs));
				return env;
			}
		}

		throw error(METADATA_KEY + " does not contain " + EXPECTED_ALG + ", the algorithm the backchannel "
				+ "authentication request is signed with",
			args("expected", EXPECTED_ALG, "actual", algs));
	}
}
