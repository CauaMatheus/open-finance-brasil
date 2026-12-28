package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.List;

/**
 * The registration response has to be coherent with the CIBA metadata the request sent before the client is used.
 * Every mismatch is reported at once, each naming the value requested next to the value received. The CIBA grant type
 * is required; the other fields are compared only when returned (absent or null counts as not returned), since the
 * journey obliges the receiver to validate them but not the server to return them.
 */
public class EnsureCibaDynamicRegistrationResponseMatchesRequest extends AbstractCondition {

	public static final String CIBA_GRANT_TYPE = "urn:openid:params:grant-type:ciba";
	public static final String GRANT_TYPES = "grant_types";
	public static final String DELIVERY_MODE = "backchannel_token_delivery_mode";
	public static final String NOTIFICATION_ENDPOINT = "backchannel_client_notification_endpoint";
	public static final String SIGNING_ALG = "backchannel_authentication_request_signing_alg";
	public static final String USER_CODE = "backchannel_user_code_parameter";

	private static final List<String> ECHOED_FIELDS = List.of(DELIVERY_MODE, NOTIFICATION_ENDPOINT, SIGNING_ALG, USER_CODE);

	@Override
	@PreEnvironment(required = {"dynamic_registration_request", "dynamic_registration_endpoint_response"})
	public Environment evaluate(Environment env) {
		JsonObject request = env.getObject("dynamic_registration_request");
		JsonObject response = getJsonObjectFromEnvironment(env, "dynamic_registration_endpoint_response", "body_json",
			"Dynamic registration response body");

		JsonObject mismatches = mismatches(request, response);
		if (!mismatches.isEmpty()) {
			throw error("The dynamic registration response does not carry the CIBA metadata the request sent: "
					+ String.join(", ", mismatches.keySet()),
				args("mismatches", mismatches));
		}

		logSuccess("The dynamic registration response carries the CIBA metadata the request sent",
			args(GRANT_TYPES, response.get(GRANT_TYPES), DELIVERY_MODE, response.get(DELIVERY_MODE),
				NOTIFICATION_ENDPOINT, response.get(NOTIFICATION_ENDPOINT), SIGNING_ALG, response.get(SIGNING_ALG),
				USER_CODE, response.get(USER_CODE)));
		return env;
	}

	/**
	 * Keyed by field, in the order checked, each entry carrying the value requested and the value received.
	 */
	JsonObject mismatches(JsonObject request, JsonObject response) {
		JsonObject mismatches = new JsonObject();

		JsonElement grantTypes = response.get(GRANT_TYPES);
		if (!containsString(grantTypes, CIBA_GRANT_TYPE)) {
			mismatches.add(GRANT_TYPES, mismatch(new JsonPrimitive("contains " + CIBA_GRANT_TYPE), grantTypes));
		}

		for (String field : ECHOED_FIELDS) {
			JsonElement requested = requested(request, field);
			JsonElement received = response.get(field);
			if (received != null && !received.isJsonNull() && !requested.equals(received)) {
				mismatches.add(field, mismatch(requested, received));
			}
		}
		return mismatches;
	}

	private JsonElement requested(JsonObject request, String field) {
		JsonElement value = request.get(field);
		if (value == null) {
			throw error(field + " is missing from the dynamic registration request, so the response cannot be "
				+ "compared with it", args("dynamic_registration_request", request));
		}
		return value;
	}

	private static boolean containsString(JsonElement array, String expected) {
		if (array == null || !array.isJsonArray()) {
			return false;
		}
		for (JsonElement entry : array.getAsJsonArray()) {
			if (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString() && expected.equals(OIDFJSON.getString(entry))) {
				return true;
			}
		}
		return false;
	}

	private static JsonObject mismatch(JsonElement requested, JsonElement received) {
		JsonObject mismatch = new JsonObject();
		mismatch.add("requested", requested);
		mismatch.add("received", received);
		return mismatch;
	}
}
