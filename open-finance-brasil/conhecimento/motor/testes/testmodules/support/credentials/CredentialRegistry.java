package net.openid.conformance.openbanking_brasil.testmodules.support.credentials;

import com.google.gson.JsonObject;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import static org.apache.commons.lang3.StringUtils.isEmpty;

/**
 * Looks up a named credential's mTLS pair or JWKS.
 */
public final class CredentialRegistry {

	private static final AtomicReference<Map<String, CredentialEntry>> credentialsReference =
		new AtomicReference<>(Map.of());

	public record MtlsCredential(String cert, String key, String ca) {
	}

	public static void configure(Map<String, CredentialEntry> credentials) {

		credentialsReference.set(credentials == null ? Map.of() : credentials);
	}

	public static MtlsCredential mtls(String name) {
		CredentialEntry entry = entry(name);
		if (isEmpty(entry.cert()) || isEmpty(entry.key())) {
			throw new IllegalStateException("Credential '" + name + "' is not configured with both a cert and a key");
		}
		return new MtlsCredential(entry.cert(), entry.key(), entry.ca());
	}

	public static JsonObject jwks(String name) {
		CredentialEntry entry = entry(name);
		JsonObject jwks = entry.jwks();

		if (jwks != null) {
			if (jwks.isEmpty()) {
				throw new IllegalStateException("Credential '" + name + "' has a jwks that is not a valid JSON");
			}
			return jwks;
		}

		if (isEmpty(entry.key())) {
			throw new IllegalStateException("Credential '" + name + "' is not configured with a jwks or a signing key");
		}

		return new SigningJwkBuilder().build(entry.key(), entry.kid());
	}

	private static CredentialEntry entry(String name) {
		CredentialEntry entry = credentialsReference.get().get(name);
		if (entry == null) {
			throw new IllegalStateException("Credential '" + name + "' is not configured");
		}
		return entry;
	}

	private CredentialRegistry() {
	}
}
