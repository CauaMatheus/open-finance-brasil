package net.openid.conformance.extensions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.nimbusds.jose.jwk.JWK;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class DirectoryRootsService {

	private static final Logger LOG = LoggerFactory.getLogger(DirectoryRootsService.class);
	private static final int TIMEOUT_MILLISECONDS = 15000;

	private final RestTemplate restTemplate;
	private final String directoryRootsUri;

	public DirectoryRootsService(String directoryRootsUri) {
		this.directoryRootsUri = directoryRootsUri;
		this.restTemplate = createRestTemplate();
	}

	@Cacheable(value = "directoryRoots", sync = true)
	public List<X509Certificate> getRootCertificates() {
		JsonObject directoryRoots = getDirectoryRoots();
		JsonArray keys = directoryRoots.getAsJsonArray("keys");
		List<X509Certificate> certificates = new ArrayList<>();
		keys.forEach(key -> {
			List<X509Certificate> chain = extractCertificateFromJwk(key);
			certificates.addAll(chain);
		});
		return List.copyOf(certificates);
	}

	private JsonObject getDirectoryRoots() {
		LOG.info("Calling directory roots");
		ResponseEntity<String> forEntity;
		try {
			forEntity = restTemplate.getForEntity(directoryRootsUri, String.class);
		} catch (RestClientException e) {
			throw new DirectoryRootsUnavailableException("Could not obtain the certificate roots published by the directory on " + directoryRootsUri, e);
		}
		if (!forEntity.getStatusCode().is2xxSuccessful()) {
			throw new DirectoryRootsUnavailableException("Could not obtain the certificate roots published by the directory on " + directoryRootsUri + ", the directory answered " + forEntity.getStatusCode());
		}
		return normaliseDirectoryRoots(forEntity.getBody());
	}

	static JsonObject normaliseDirectoryRoots(String body) {
		if (body == null || body.isBlank()) {
			throw new DirectoryRootsUnavailableException("Directory roots endpoint returned an empty body");
		}
		JsonElement parsed;
		try {
			parsed = JsonParser.parseString(body);
		} catch (JsonSyntaxException e) {
			throw new DirectoryRootsUnavailableException("Directory roots endpoint returned a body that is not valid JSON", e);
		}
		if (parsed.isJsonArray()) {
			JsonObject wrapper = new JsonObject();
			wrapper.add("keys", parsed.getAsJsonArray());
			return wrapper;
		}
		if (parsed.isJsonObject() && parsed.getAsJsonObject().has("keys") && parsed.getAsJsonObject().get("keys").isJsonArray()) {
			return parsed.getAsJsonObject();
		}
		throw new DirectoryRootsUnavailableException("Unexpected directory roots payload: expected a JWK array or a JWK Set object with a 'keys' array");
	}

	@CacheEvict(value = "directoryRoots", allEntries = true)
	@Scheduled(fixedRateString = "1200000")
	public void emptyDirectoryRootsCache() {
		LOG.info("Emptying directory roots cache");
	}

	private List<X509Certificate> extractCertificateFromJwk(JsonElement jwk){
		JWK parsedJwk;
		try {
			parsedJwk = JWK.parse(jwk.toString());
		} catch (ParseException e) {
			LOG.error("Error parsing JWK", e);
			throw new DirectoryRootsUnavailableException("Could not parse a JWK from the directory roots payload", e);
		}

		return parsedJwk.getParsedX509CertChain();
	}

	private static RestTemplate createRestTemplate() {
		SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
		requestFactory.setConnectTimeout(TIMEOUT_MILLISECONDS);
		requestFactory.setReadTimeout(TIMEOUT_MILLISECONDS);

		RestTemplate restTemplate = new RestTemplate(requestFactory);
		restTemplate.setErrorHandler(new DefaultResponseErrorHandler() {
			@Override
			public boolean hasError(ClientHttpResponse response) throws IOException {
				return false;
			}
		});
		return restTemplate;
	}
}
