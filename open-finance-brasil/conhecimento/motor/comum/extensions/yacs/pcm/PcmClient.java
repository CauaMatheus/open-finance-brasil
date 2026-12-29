package net.openid.conformance.extensions.yacs.pcm;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import net.openid.conformance.extensions.yacs.dcr.DirectoryCredentialResolver;
import net.openid.conformance.extensions.yacs.dcr.DirectoryCredentials;
import net.openid.conformance.testmodule.OIDFJSON;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.io.BasicHttpClientConnectionManager;
import org.apache.hc.client5.http.socket.ConnectionSocketFactory;
import org.apache.hc.client5.http.socket.PlainConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.core5.http.config.Registry;
import org.apache.hc.core5.http.config.RegistryBuilder;
import org.apache.hc.core5.util.Timeout;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import java.net.URI;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class PcmClient {

	public enum EndpointType {
		REPORT,
		CREDIT_PORTABILITIES_CLIENT_REPORT
	}

	private static final Logger LOG = LoggerFactory.getLogger(PcmClient.class);
	private static final Pattern UUID_PATTERN =
		Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");
	private static final ObjectMapper MAPPER = new ObjectMapper()
		.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
		.setDateFormat(new StdDateFormat().withColonInTimeZone(true));

	private final DirectoryCredentialResolver directoryCredentialResolver;
	private final String tokenEndpoint;
	private final String pcmEndpoint;
	private final String pcmCreditPortabilitiesClientEndpoint;
	private final TrustManager[] trustManagers;

	private static final class Bundle {
		final RestTemplate restTemplate;
		final String clientId;
		final String orgId;
		final String softwareStatementId;
		final String certId;
		PcmToken token;
		Bundle(RestTemplate restTemplate, String clientId, String orgId, String softwareStatementId, String certId) {
			this.restTemplate = restTemplate;
			this.clientId = clientId;
			this.orgId = orgId;
			this.softwareStatementId = softwareStatementId;
			this.certId = certId;
		}
	}

	private final ConcurrentHashMap<String, Bundle> bundles = new ConcurrentHashMap<>();

	// fields that are persisted for debugging but must never be sent to PCM
	private static final String[] INTERNAL_ONLY_FIELDS = {
		"prevStatus", "status", "reportId", "pairedReportId", "createdAt", "updatedAt", "testModuleName",
		"pcmEndpoint", "pcmHttpMethod", "reportingOrgId", "reportingSoftwareStatementId", "reportingCertId",
		"pcmResponseRaw"
	};

	private static final FilterProvider FILTERS = new SimpleFilterProvider()
		.addFilter("pcmEventFilter", SimpleBeanPropertyFilter.serializeAllExcept(INTERNAL_ONLY_FIELDS));

	private static final FilterProvider CREDIT_PORTABILITY_FILTERS = new SimpleFilterProvider()
		.addFilter("pcmEventFilter", SimpleBeanPropertyFilter.serializeAllExcept(
			Stream.concat(Arrays.stream(INTERNAL_ONLY_FIELDS), Stream.of("additionalInfo")).toArray(String[]::new)));

	public PcmClient(DirectoryCredentialResolver directoryCredentialResolver, String pcmTokenEndpoint, String pcmReportEndpoint, String pcmCreditPortabilitiesClientEndpoint, String pcmCaPath) {
		this.directoryCredentialResolver = directoryCredentialResolver;
		this.tokenEndpoint = pcmTokenEndpoint;
		this.pcmEndpoint = pcmReportEndpoint;
		this.pcmCreditPortabilitiesClientEndpoint = pcmCreditPortabilitiesClientEndpoint;
		this.trustManagers = PcmTrustManagers.fromPemBundle(pcmCaPath);
	}

	public boolean sendEvent(PcmEvent event) throws PcmCommsFailedException {
		return sendEvent(event, EndpointType.REPORT);
	}

	public boolean sendEvent(PcmEvent event, EndpointType endpointType) throws PcmCommsFailedException {
		Bundle bundle = ensureBundle(event.getClientSSId());
		if (bundle == null) {
			LOG.warn("Skipping send - no credentials mapped for clientSSId={}; endpoint={} {}; fapiInteractionId={}; testModule={}",
				event.getClientSSId(), event.getHttpMethod(), event.getEndpoint(),
				event.getFapiInteractionId(), event.getTestModuleName());
			return false;
		}
		ensureTokenReady(bundle, event);

		applyReportingMetadata(event, bundle, resolveEndpoint(endpointType), "POST");

		List<PcmEvent> events = List.of(event);
		LOG.info("Sending {} PCM events", events.size());
		HttpHeaders headers = new HttpHeaders();

		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setBearerAuth(bundle.token.getAccessToken());

		String body = serializeForPcm(events, endpointType);

		HttpEntity<String> request = new HttpEntity<>(body, headers);
		String endpoint = resolveEndpoint(endpointType);

		try {
			LOG.info("Sending PCM event request - {}", body);
			ResponseEntity<String> response = bundle.restTemplate.exchange(endpoint, HttpMethod.POST, request, String.class);
			LOG.info("PCM event sent: {}", response.getStatusCode());
			String responseBody = response.getBody();

			long declaredLength = response.getHeaders().getContentLength();
			int receivedLength = responseBody == null ? 0 : responseBody.length();
			if (declaredLength >= 0 && declaredLength != receivedLength) {
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event,
					"PCM response truncated: Content-Length=" + declaredLength + " but received " + receivedLength
						+ " chars; contentType=" + response.getHeaders().getContentType() + "; " + bodyForLog(responseBody)));
			}

			if (responseBody == null || responseBody.isEmpty()) {
				LOG.info("Response Body is null or empty");
				return false;
			}

			return parseSendResponse(event, responseBody);
		} catch (HttpClientErrorException e) {
			PcmLog.Reason reason = PcmLog.classifyHttpStatus(e.getStatusCode().value());
			LOG.error(PcmLog.format(reason, event, "status=" + e.getStatusCode().value()), e);
			return false;
		} catch (ResourceAccessException e) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PCM_NETWORK_ERROR, event,
				e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			return false;
		}
	}

	boolean parseSendResponse(PcmEvent event, String responseBody) {
		// keep the verbatim PCM response for debugging
		event.setPcmResponseRaw(responseBody);

		JsonObject responseObject;
		try {
			responseObject = JsonParser.parseString(responseBody).getAsJsonArray().get(0).getAsJsonObject();
		} catch (JsonSyntaxException | IllegalStateException | IndexOutOfBoundsException e) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event,
				"unexpected PCM ack shape: " + e.getClass().getSimpleName() + "; " + bodyForLog(responseBody)), e);
			return false;
		}

		JsonElement reportId = responseObject.get("reportId");
		JsonElement status = responseObject.get("status");
		if (reportId == null || status == null) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event,
				"PCM ack missing " + (reportId == null ? "reportId" : "status")));
			return false;
		}
		event.setReportId(OIDFJSON.getString(reportId));
		event.setStatus(OIDFJSON.getString(status));
		LOG.info("Sent");
		return true;
	}

	private String resolveEndpoint(EndpointType type) {
		switch (type) {
			case REPORT:
				return pcmEndpoint;
			case CREDIT_PORTABILITIES_CLIENT_REPORT:
				return pcmCreditPortabilitiesClientEndpoint;
			default:
				throw new IllegalArgumentException("Unknown endpoint type: " + type);
		}
	}

	private Bundle ensureBundle(String clientSSId) {
		if (clientSSId == null || clientSSId.isBlank()) {
			return null;
		}

		Bundle existing = bundles.get(clientSSId);
		if (existing != null) {
			return existing;
		}

		try {
			DirectoryCredentials selectedCredentials = directoryCredentialResolver.bySoftwareStatementId(clientSSId);
			HttpClient httpClient = createHttpClient(selectedCredentials);
			RestTemplate restTemplate = new RestTemplate(new HttpComponentsClientHttpRequestFactory(httpClient));
			Bundle newBundle = new Bundle(restTemplate, selectedCredentials.directoryClientId(),
				selectedCredentials.orgId(), selectedCredentials.softwareStatementId(),
				certIdentifier(selectedCredentials.clientCert()));
			Bundle previousBundle = bundles.putIfAbsent(clientSSId, newBundle);
			LOG.info("PCM bundle created for clientSSId={} using directoryClientId={}", clientSSId, selectedCredentials.directoryClientId());
			return previousBundle != null ? previousBundle : newBundle;
		} catch (RuntimeException re) {
			LOG.error("No credentials for clientSSId={}", clientSSId);
			return null;
		} catch (Exception e) {
			LOG.error("Failed to create PCM http client for clientSSId={}", clientSSId);
			throw new RuntimeException(e);
		}
	}

	private void ensureTokenReady(Bundle bundle, PcmEvent event) throws PcmCommsFailedException {
		if (bundle == null) {
			throw new PcmCommsFailedException();
		}
		if (bundle.token == null || bundle.token.isExpired()) {
			PcmToken token = getToken(tokenEndpoint, bundle.clientId, bundle.restTemplate, event);
			if (token == null) {
				throw new PcmCommsFailedException();
			}
			bundle.token = token;
		}
	}

	public PcmToken getToken(String tokenEndpoint, String clientId, RestTemplate restTemplate, PcmEvent event) {
		LOG.info("Preparing to retrieve token for PCM");
		HttpHeaders headers = new HttpHeaders();

		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
		requestBody.add("grant_type", "client_credentials");
		requestBody.add("client_id", clientId);

		HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(requestBody, headers);

		String jsonString;

		try {
			jsonString = restTemplate.postForObject(tokenEndpoint, request, String.class);
		} catch (RestClientException e) {
			LOG.error(PcmLog.format(PcmLog.Reason.PCM_TOKEN_ERROR, event,
				"token request failed: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			return null;
		}

		LOG.info("Token for PCM retrieved");

		if (jsonString == null || jsonString.isBlank()) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event, "empty PCM token response"));
			return null;
		}
		try {
			JsonObject token = JsonParser.parseString(jsonString).getAsJsonObject();
			return new PcmToken(token);
		} catch (JsonSyntaxException | IllegalStateException e) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event,
				"unparseable PCM token response: " + e.getClass().getSimpleName()), e);
			return null;
		}
	}

	private HttpClient createHttpClient(DirectoryCredentials credentials)
		throws NoSuchAlgorithmException,
		KeyManagementException {

		HttpClientBuilder builder = HttpClientBuilder.create()
			.useSystemProperties();

		builder.setDefaultRequestConfig(RequestConfig.custom().build());

		KeyManager[] km = credentials.mtlsKeymanagers();

		SSLContext sc = SSLContext.getInstance("TLS");
		sc.init(km, trustManagers, new SecureRandom());


		String[] suites = {"TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384"};

		SSLConnectionSocketFactory sslConnectionFactory = SSLConnectionSocketFactoryBuilder.create()
			.setSslContext(sc)
			.setTlsVersions("TLSv1.2")
			.setCiphers(suites)
			.build();


		Registry<ConnectionSocketFactory> registry = RegistryBuilder.<ConnectionSocketFactory> create()
			.register("https", sslConnectionFactory)
			.register("http", new PlainConnectionSocketFactory())
			.build();

		BasicHttpClientConnectionManager ccm = new BasicHttpClientConnectionManager(registry);
		int timeout = 60;
		ccm.setConnectionConfig(ConnectionConfig.custom()
			.setConnectTimeout(Timeout.ofSeconds(timeout))
			.setSocketTimeout(Timeout.ofSeconds(timeout))
			.setTimeToLive(Timeout.ofSeconds(timeout))
			.build());
		builder.setConnectionManager(ccm);

		builder.disableRedirectHandling();

		builder.disableAutomaticRetries();

		builder.disableContentCompression();

		HttpClient httpClient = builder.build();
		return httpClient;
	}

	public boolean getPcmUpdatedReport(PcmEvent event) throws PcmCommsFailedException {
		return getPcmUpdatedReport(event, EndpointType.REPORT);
	}

	public boolean getPcmUpdatedReport(PcmEvent event, EndpointType endpointType) throws PcmCommsFailedException {
		String fapiInteractionId = event.getFapiInteractionId();
		if (!isValidFapiInteractionId(fapiInteractionId)) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_UNEXPECTED_FORMAT, event,
				"skipping fetch - fapiInteractionId is not a UUID"));
			return false;
		}

		Bundle bundle = ensureBundle(event.getClientSSId());
		if (bundle == null) {
			LOG.warn("Skipping fetch - no credentials mapped for clientSSId={}; endpoint={} {}; fapiInteractionId={}; testModule={}",
				event.getClientSSId(), event.getHttpMethod(), event.getEndpoint(),
				event.getFapiInteractionId(), event.getTestModuleName());
			return false;
		}
		ensureTokenReady(bundle, event);

		URI url = reportUrl(resolveEndpoint(endpointType), fapiInteractionId);

		applyReportingMetadata(event, bundle, url.toString(), "GET");

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setBearerAuth(bundle.token.getAccessToken());

		ResponseEntity<String> response = callWithRetry(bundle.restTemplate, url, headers, event);
		String responseBody = response.getBody();

		// SERVICE_UNAVAILABLE is the retry-exhaustion sentinel; callWithRetry already logged the failure
		if (response.getStatusCode() == HttpStatus.SERVICE_UNAVAILABLE) {
			return false;
		}

		if (responseBody == null || responseBody.isEmpty()) {
			LOG.info("Response Body is null or empty");
			return false;
		}

		return applyUpdatedReport(event, responseBody);
	}

	public static boolean isValidFapiInteractionId(String fapiInteractionId) {
		return fapiInteractionId != null && UUID_PATTERN.matcher(fapiInteractionId).matches();
	}

	// Converts the fapiInteractionId to lowercase as PCM's gateway route match is case-sensitive
	static URI reportUrl(String base, String fapiInteractionId) {
		String lowered = fapiInteractionId.toLowerCase(Locale.ROOT);
		return UriComponentsBuilder.fromUriString(base).pathSegment(lowered).encode().build().toUri();
	}

	boolean applyUpdatedReport(PcmEvent event, String responseBody) {
		event.setPcmResponseRaw(responseBody);

		JsonObject responseObject;
		try {
			responseObject = JsonParser.parseString(responseBody).getAsJsonObject();
		} catch (JsonSyntaxException | IllegalStateException e) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_PARSE_ERROR, event,
				"unexpected PCM report shape: " + e.getClass().getSimpleName() + "; " + bodyForLog(responseBody)), e);
			return false;
		}

		String pairedReportId = optString(responseObject, "pairedReportId");
		if (pairedReportId != null) {
			event.setPairedReportId(pairedReportId);
		}
		String createdAt = optString(responseObject, "createdAt");
		if (createdAt != null) {
			event.setCreatedAt(Date.from(Instant.parse(createdAt)));
		}
		String updatedAt = optString(responseObject, "updatedAt");
		if (updatedAt != null) {
			event.setUpdatedAt(Date.from(Instant.parse(updatedAt)));
		}
		String status = optString(responseObject, "status");
		if (status != null) {
			event.setPrevStatus(event.getStatus());
			event.setStatus(status);
		}
		return true;
	}

	static String serializeForPcm(List<PcmEvent> events, EndpointType endpointType) {
		return writeForPcm(events, endpointType);
	}

	static String serializeForPcm(PcmEvent event, EndpointType endpointType) {
		return writeForPcm(event, endpointType);
	}

	private static String writeForPcm(Object value, EndpointType endpointType) {
		FilterProvider filter = endpointType == EndpointType.CREDIT_PORTABILITIES_CLIENT_REPORT
			? CREDIT_PORTABILITY_FILTERS : FILTERS;
		try {
			return MAPPER.writer(filter).writeValueAsString(value);
		} catch (JsonProcessingException e) {
			throw new RuntimeException(e);
		}
	}

	public static EndpointType resolveEndpointTypeByEvent(PcmEvent event) {
		String ep = event.getEndpoint();
		if (ep != null && ep.startsWith(CreditPortabilityDecorator.CREDIT_PORTABILITY_PREFIX)) {
			return EndpointType.CREDIT_PORTABILITIES_CLIENT_REPORT;
		}
		return EndpointType.REPORT;
	}

	private void applyReportingMetadata(PcmEvent event, Bundle bundle, String pcmEndpoint, String method) {
		event.setPcmEndpoint(pcmEndpoint);
		event.setPcmHttpMethod(method);
		event.setReportingOrgId(bundle.orgId);
		event.setReportingSoftwareStatementId(bundle.softwareStatementId);
		event.setReportingCertId(bundle.certId);
	}

	private static String optString(JsonObject obj, String key) {
		JsonElement element = obj.get(key);
		if (element == null || element.isJsonNull()) {
			return null;
		}
		return OIDFJSON.getString(element);
	}

	// Renders the raw PCM body for a failure log, with its length so truncated responses are obvious.
	static String bodyForLog(String body) {
		if (body == null) {
			return "len=-1; body=null";
		}
		String trimmed = body.length() > 1000 ? body.substring(0, 1000) + "...(truncated)" : body;
		return "len=" + body.length() + "; body=" + trimmed;
	}

	private static String certIdentifier(X509Certificate cert) {
		if (cert == null) {
			return null;
		}
		return cert.getSubjectX500Principal().getName() + " #" + cert.getSerialNumber();
	}

	public ResponseEntity<String> callWithRetry(RestTemplate restTemplate, URI url, HttpHeaders headers, PcmEvent event) {
		int maxAttempts = 3;
		long delay = 500;

		HttpEntity<String> entity = new HttpEntity<>(headers);

		RestClientException lastError = null;
		for (int attempt = 1; attempt <= maxAttempts; attempt++) {
			try {
				return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
			} catch (HttpClientErrorException ex) {
				LOG.error(PcmLog.format(PcmLog.classifyHttpStatus(ex.getStatusCode().value()), event,
					"GET report failed with status " + ex.getStatusCode().value()), ex);
				return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
					.body("Failed to fetch response from " + url);
			} catch (RestClientException ex) {
				lastError = ex;
				LOG.info("Attempt {} failed for URL: {} -> {}", attempt, url, ex.getMessage());
				if (attempt < maxAttempts) {
					try {
						Thread.sleep(delay * attempt);
					} catch (InterruptedException ie) {
						Thread.currentThread().interrupt();
						break;
					}
				}
			}
		}

		// reached only on failure (retries exhausted or interrupted) - always log the reason
		String cause = lastError != null
			? lastError.getClass().getSimpleName() + ": " + lastError.getMessage()
			: "interrupted";
		LOG.error(PcmLog.format(PcmLog.Reason.PCM_NETWORK_ERROR, event,
			"GET report failed (" + cause + ")"), lastError);

		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
			.body("FAILED to fetch response from " + url);
	}

	public static class PcmCommsFailedException extends Exception {

		public static final long serialVersionUID = 48322L;

	}
}
