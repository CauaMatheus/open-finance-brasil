package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.ConditionError;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Duration;
import java.util.Locale;

public class FetchSoftwareStatementTransportJwksFromDirectory extends AbstractCondition {

	public static final String TRANSPORT_JWKS_ENV_KEY = "ciba_ping_software_statement_transport_jwks";

	public static final String UNKNOWN_SOFTWARE_STATEMENT_ENV_KEY = "ciba_ping_unknown_software_statement";

	static final String KEYSTORE_CONFIG_PATH = "directory.keystore";

	private static final Duration KEYSTORE_TIMEOUT = Duration.ofSeconds(10);

	@Override
	@PreEnvironment(required = {"config", ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY},
		strings = EnsurePingCertificateMatchesAuthorisationServerOrganisation.MATCHED_ORGANISATION_ENV_KEY)
	@PostEnvironment(required = TRANSPORT_JWKS_ENV_KEY)
	public Environment evaluate(Environment env) {
		String organisationId = env.getString(EnsurePingCertificateMatchesAuthorisationServerOrganisation.MATCHED_ORGANISATION_ENV_KEY)
			.toLowerCase(Locale.ROOT);
		String softwareId = Strings.nullToEmpty(env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY,
			ExtractCibaPingCertificateSubject.SOFTWARE_ID_SUBJECT_KEY)).toLowerCase(Locale.ROOT);
		URI jwksUri = transportJwksUri(env, organisationId, softwareId);

		log("Fetching the transport keys the Directory publishes for the software statement in the certificate "
			+ "the holder presented on the ping notification", args("jwks_uri", jwksUri.toString()));

		String body;
		try {
			body = getTransportJwks(jwksUri);
		} catch (HttpStatusCodeException e) {
			if (e.getStatusCode().value() == HttpStatus.NOT_FOUND.value()) {
				env.putString(UNKNOWN_SOFTWARE_STATEMENT_ENV_KEY, softwareId);
				throw error("The UID of the certificate the holder presented on the ping notification is not a "
						+ "software statement of the organisation of the authorisation server under test: the "
						+ "Directory keystore has no transport keys for it. The holder must deliver pings with a "
						+ "transport certificate issued for one of its own software statements.",
					args("organisation_id", organisationId, "software_statement_id", softwareId,
						"jwks_uri", jwksUri.toString(), "status", e.getStatusCode().value()));
			}
			throw keystoreUnavailable(jwksUri, e);
		} catch (RestClientException | IllegalArgumentException e) {
			throw keystoreUnavailable(jwksUri, e);
		}

		JsonObject jwks = parse(jwksUri, body);
		env.putObject(TRANSPORT_JWKS_ENV_KEY, jwks);

		logSuccess("Obtained the transport keys the Directory publishes for the software statement in the "
				+ "certificate the holder presented on the ping notification",
			args("jwks_uri", jwksUri.toString(), "keys", jwks.getAsJsonArray("keys").size()));

		return env;
	}

	protected String getTransportJwks(URI jwksUri) {
		SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
		requestFactory.setConnectTimeout(KEYSTORE_TIMEOUT);
		requestFactory.setReadTimeout(KEYSTORE_TIMEOUT);

		return new RestTemplate(requestFactory).getForObject(jwksUri, String.class);
	}

	private URI transportJwksUri(Environment env, String organisationId, String softwareId) {
		String keystore = getStringFromEnvironment(env, "config", KEYSTORE_CONFIG_PATH,
			"Directory keystore base in test configuration");

		try {
			return UriComponentsBuilder.fromUriString(keystore)
				.pathSegment(organisationId, softwareId, "transport.jwks")
				.encode()
				.build()
				.toUri();
		} catch (IllegalArgumentException | IllegalStateException e) {
			throw error("The 'Directory keystore base' field in the test configuration is not a valid URL, so the "
					+ "certificate the holder presented on the ping notification could not be validated. This is a "
					+ "fault on the Conformance Suite's side, not a finding against the holder.", e,
				args("config_field", KEYSTORE_CONFIG_PATH, "value", keystore));
		}
	}

	private JsonObject parse(URI jwksUri, String body) {
		JsonElement parsed;
		try {
			parsed = JsonParser.parseString(Strings.nullToEmpty(body));
		} catch (JsonSyntaxException e) {
			throw error("The transport keys the Directory keystore returned are not valid JSON, so the certificate "
				+ "the holder presented on the ping notification could not be validated. This is a fault on the "
				+ "Conformance Suite's side, not a finding against the holder.", e,
				args("jwks_uri", jwksUri.toString()));
		}

		if (!parsed.isJsonObject() || !parsed.getAsJsonObject().has("keys")
				|| !parsed.getAsJsonObject().get("keys").isJsonArray()) {
			throw error("The Directory keystore did not return a JWK set with a 'keys' array, so the certificate "
					+ "the holder presented on the ping notification could not be validated. This is a fault on the "
					+ "Conformance Suite's side, not a finding against the holder.",
				args("jwks_uri", jwksUri.toString(), "body", body));
		}

		return parsed.getAsJsonObject();
	}

	private ConditionError keystoreUnavailable(URI jwksUri, RuntimeException e) {
		return error("The Directory keystore could not be read, so the certificate the holder presented on the ping "
				+ "notification could not be validated. This is a fault on the Conformance Suite's side, not a "
				+ "finding against the holder.", e,
			args("jwks_uri", jwksUri.toString()));
	}
}
