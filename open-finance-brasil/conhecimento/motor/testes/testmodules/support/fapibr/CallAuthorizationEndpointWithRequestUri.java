package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import com.google.common.base.Strings;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.AbstractCallEndpointWithGet;
import net.openid.conformance.openid.federation.IgnoreErrorsErrorHandler;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.net.URLEncodedUtils;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;

public class CallAuthorizationEndpointWithRequestUri extends AbstractCallEndpointWithGet {

	public static final String RESPONSE_KEY = "fapi_br_authorization_endpoint_response";

	public static final String AUTHORIZATION_RESPONSE_KEY = "authorization_endpoint_response";

	public static final String ERROR_FIELD = "error";

	public static final String ERROR_DESCRIPTION_FIELD = "error_description";

	protected static final String AUTHORIZATION_ENDPOINT_NAME = "authorization";

	@Override
	@PreEnvironment(strings = "redirect_to_authorization_endpoint")
	@PostEnvironment(required = {RESPONSE_KEY, AUTHORIZATION_RESPONSE_KEY})
	public Environment evaluate(Environment env) {

		String authorizationUrl = env.getString("redirect_to_authorization_endpoint");

		this.endpointName = AUTHORIZATION_ENDPOINT_NAME;
		this.responseEnvironmentKey = RESPONSE_KEY;
		addFullResponse(env, getAuthorizationEndpoint(env, authorizationUrl));

		JsonObject authorizationResponse = parseAuthorizationResponse(
			env.getString(RESPONSE_KEY, "headers.location"));

		addErrorFromResponseBody(env.getObject(RESPONSE_KEY), authorizationResponse);

		env.putObject(AUTHORIZATION_RESPONSE_KEY, authorizationResponse);

		logSuccess("Called the authorization endpoint with the request_uri",
			args("authorization_endpoint_response", authorizationResponse, "http_status", env.getInteger(RESPONSE_KEY, "status")));

		return env;
	}

	protected ResponseEntity<String> getAuthorizationEndpoint(Environment env, String authorizationUrl) {

		URI authorizationUri = toUri(authorizationUrl);
		RestTemplate restTemplate = buildRestTemplate(env);

		try {
			return restTemplate.exchange(authorizationUri, HttpMethod.GET,
				authorizationEndpointEntity(), String.class);
		} catch (RestClientException e) {
			throw error("Call to the authorization endpoint failed", e,
				args("authorization_endpoint_url", authorizationUrl));
		}
	}

	protected HttpEntity<?> authorizationEndpointEntity() {
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(List.of(MediaType.ALL));
		return new HttpEntity<>(headers);
	}

	protected RestTemplate buildRestTemplate(Environment env) {
		try {
			RestTemplate restTemplate = createRestTemplate(env);
			restTemplate.setErrorHandler(new IgnoreErrorsErrorHandler());
			return restTemplate;
		} catch (UnrecoverableKeyException | KeyManagementException | CertificateException | InvalidKeySpecException |
				 NoSuchAlgorithmException | KeyStoreException | IOException e) {
			throw error("Error creating HTTP client for the authorization endpoint call", e);
		}
	}

	protected URI toUri(String authorizationUrl) {
		try {
			return URI.create(authorizationUrl);
		} catch (IllegalArgumentException e) {
			throw error("The authorization endpoint URL is not a valid URI", e,
				args("authorization_endpoint_url", authorizationUrl));
		}
	}

	protected void addErrorFromResponseBody(JsonObject fullResponse, JsonObject authorizationResponse) {

		if (authorizationResponse.has(ERROR_FIELD) || fullResponse == null) {
			return;
		}

		JsonElement body = fullResponse.get("body_json");
		if (body == null || !body.isJsonObject()) {
			return;
		}

		JsonObject bodyObject = body.getAsJsonObject();
		if (!bodyObject.has(ERROR_FIELD)) {
			return;
		}

		authorizationResponse.add(ERROR_FIELD, bodyObject.get(ERROR_FIELD));
		if (bodyObject.has(ERROR_DESCRIPTION_FIELD)) {
			authorizationResponse.add(ERROR_DESCRIPTION_FIELD, bodyObject.get(ERROR_DESCRIPTION_FIELD));
		}
	}

	protected JsonObject parseAuthorizationResponse(String location) {
		JsonObject parsed = new JsonObject();

		if (location == null) {
			return parsed;
		}

		UriComponents uri = UriComponentsBuilder.fromUriString(location).build();
		addParams(parsed, uri.getQuery());
		addParams(parsed, uri.getFragment());

		return parsed;
	}

	@SuppressWarnings("deprecation")
	private void addParams(JsonObject target, String encodedParams) {
		if (Strings.isNullOrEmpty(encodedParams)) {
			return;
		}

		for (NameValuePair pair : URLEncodedUtils.parse(encodedParams, StandardCharsets.UTF_8, '&')) {
			if (!target.has(pair.getName())) {
				target.addProperty(pair.getName(), pair.getValue());
			}
		}
	}
}
