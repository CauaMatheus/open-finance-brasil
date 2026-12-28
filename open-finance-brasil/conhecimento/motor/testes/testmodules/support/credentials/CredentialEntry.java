package net.openid.conformance.openbanking_brasil.testmodules.support.credentials;

import com.google.gson.JsonObject;

/**
 * One named credential, bound from a {@code <group>.credentials.<name>.*} map.
 */
public record CredentialEntry(String cert, String key, JsonObject jwks, String kid, String ca) {
}
