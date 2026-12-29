package net.openid.conformance.extensions.yacs;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.socket.ConnectionSocketFactory;
import org.apache.hc.client5.http.socket.PlainConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.core5.http.config.Registry;
import org.apache.hc.core5.http.config.RegistryBuilder;
import org.apache.hc.core5.ssl.SSLContexts;
import org.apache.hc.core5.ssl.TrustStrategy;
import org.apache.hc.core5.util.Timeout;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

@Service
public class CachedDiscoveryDocumentService {

	private static final Logger LOG = LoggerFactory.getLogger(CachedDiscoveryDocumentService.class);
	private final RestTemplate restTemplate;

	public CachedDiscoveryDocumentService() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
		this.restTemplate = createRestTemplate();
	}

	@Cacheable("discoveryDocument")
	public JsonObject getDiscoveryDocument(String directoryDiscoveryUri, boolean mtlsAliases) {
		LOG.info("Fetching discovery document from {}", directoryDiscoveryUri);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(MediaType.parseMediaTypes("application/json"));
		HttpEntity<String> request = new HttpEntity<>(null, headers);

		ResponseEntity<String> response = restTemplate.exchange(directoryDiscoveryUri, HttpMethod.GET, request, String.class);

		if (!response.getStatusCode().is2xxSuccessful()) {
			throw new RuntimeException("Failed to retrieve discovery document from " + directoryDiscoveryUri
				+ ". Status: " + response.getStatusCode());
		}

		String body = response.getBody();
		JsonObject discoveryDocument = JsonParser.parseString(body).getAsJsonObject();

		if (mtlsAliases && discoveryDocument.has("mtls_endpoint_aliases")) {
			discoveryDocument = discoveryDocument.getAsJsonObject("mtls_endpoint_aliases");
		}

		return discoveryDocument;
	}

	@CacheEvict(value = "discoveryDocument", allEntries = true)
	@Scheduled(fixedRateString = "1200000")
	public void evictDiscoveryDocumentCache() {
		LOG.debug("Evicting cached discovery document.");
	}

	private RestTemplate createRestTemplate()
		throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {

		TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;

		SSLContext sslContext = SSLContexts.custom()
			.loadTrustMaterial(null, acceptingTrustStrategy)
			.build();

		SSLConnectionSocketFactory csf = SSLConnectionSocketFactoryBuilder.create()
			.setSslContext(sslContext)
			.build();

		Registry<ConnectionSocketFactory> registry = RegistryBuilder.<ConnectionSocketFactory>create()
			.register("https", csf)
			.register("http", new PlainConnectionSocketFactory())
			.build();

		PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager(registry);
		connectionManager.setDefaultConnectionConfig(ConnectionConfig.custom()
			.setSocketTimeout(Timeout.ofMilliseconds(15000))
			.build());

		CloseableHttpClient httpClient = HttpClients.custom()
			.setConnectionManager(connectionManager)
			.build();

		HttpComponentsClientHttpRequestFactory requestFactory =
			new HttpComponentsClientHttpRequestFactory();

		requestFactory.setHttpClient(httpClient);
		requestFactory.setConnectTimeout(15000);
		requestFactory.setConnectionRequestTimeout(15000);
		requestFactory.setReadTimeout(15000);

		RestTemplate restTemplate = new RestTemplate(new BufferingClientHttpRequestFactory(requestFactory));


		restTemplate.setErrorHandler(new DefaultResponseErrorHandler() {
			@Override
			public boolean hasError(ClientHttpResponse response) throws IOException {
				return false;
			}
		});
		return restTemplate;
	}

}
