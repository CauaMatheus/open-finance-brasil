package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.util.TlsSocketFactoryBuilder;
import net.openid.conformance.condition.util.TlsSocketFactoryRequest;
import net.openid.conformance.extensions.DirectoryRootsService;
import net.openid.conformance.extensions.DirectoryRootsUnavailableException;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.logging.TestInstanceEventLog;
import net.openid.conformance.openbanking_brasil.testmodules.support.http.TrustChainValidationX509TrustManager;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.TestLockManager;
import net.openid.conformance.testmodule.OIDFJSON;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.utils.URIUtils;
import org.apache.hc.core5.http.HttpHost;
import org.apache.hc.core5.http.protocol.HttpCoreContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.util.Pair;
import org.springframework.http.HttpMethod;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractValidateCaChainReturned extends AbstractCondition {

	private static final Logger LOG = LoggerFactory.getLogger(AbstractValidateCaChainReturned.class);
	private static final int HTTPS_PORT = 443;
	private static final int TIMEOUT_MILLIS = 15_000;

	private TestInstanceEventLog eventLog;

	@Override
	@PreEnvironment(required = {"config", "authorisation_server", "server"})
	public Environment evaluate(Environment env) {
		List<X509Certificate> directoryRoots;
		try {
			directoryRoots = getDirectoryRootsService().getRootCertificates();
		} catch (DirectoryRootsUnavailableException e) {
			throw error("The FVP could not obtain the certificate roots published by the directory, no server certificate of this participant was validated", e);
		}
		logSuccess("Obtained the certificate roots published by the directory", args("roots", directoryRoots.size()));

		JsonObject authorisationServer = env.getObject("authorisation_server");
		if (authorisationServer == null){
			throw error("Authorisation Server not present in environment test unable to continue");
		}
		String versionRegex = getVersionRegex();

		List<Pair<HttpMethod, String>> endpointRegexes = getEndpointRegexes();

		List<Pair<HttpMethod, String>> endpoints = getEndpointList(authorisationServer,versionRegex,endpointRegexes);
		JsonObject discoveryDocumentObject = env.getObject("server");
		String tokenEndpoint = extractKeyIfPresentOnMtlsObject("token_endpoint", discoveryDocumentObject);
		String registrationEndpoint = extractKeyIfPresentOnMtlsObject("registration_endpoint", discoveryDocumentObject);
		logSuccess("Extracted token_endpoint and registration_endpoint", args("token_endpoint", tokenEndpoint, "registration_endpoint", registrationEndpoint));
		endpoints.add(Pair.of(HttpMethod.GET, tokenEndpoint));
		endpoints.add(Pair.of(HttpMethod.GET,registrationEndpoint));

		List<String> failures = new ArrayList<>();
		for (Pair<HttpMethod, String> endpoint : endpoints) {
			String failure = checkServerCertificate(env, endpoint.getSecond());
			if (failure != null) {
				failures.add(failure);
			}
		}
		if (!failures.isEmpty()) {
			throw error("One or more server endpoints failed trust chain validation or could not be reached", args("failures", failures));
		}
		logSuccess("All probed endpoints returned a server certificate that chains to an accepted directory root", args("endpoints_checked", endpoints.size()));
		return env;
	}
	public String extractKeyIfPresentOnMtlsObject(String key, JsonObject discoveryDocumentObject) {
		JsonObject mtlsObject = discoveryDocumentObject.getAsJsonObject("mtls_endpoint_aliases");
		String value;
		if(mtlsObject != null && mtlsObject.has(key)) {
			value = OIDFJSON.getString(mtlsObject.get(key));
			logSuccess("Found key on mtls_endpoint_aliases", args("key", key, "value", value));
			return value;
		} else if (discoveryDocumentObject.has(key)){
			value = OIDFJSON.getString(discoveryDocumentObject.get(key));
			logSuccess("Did not find key on mtls_endpoint_aliases, returning value from root document", args("key", key, "value", value));
			return value;
		}
		throw error("Could not find key on mtls_endpoint_aliases or root document", args("key", key));
	}
	private String checkServerCertificate(Environment env, String resourceUrl) {
		HttpHost target;
		try {
			target = URIUtils.extractHost(new URI(resourceUrl));
		} catch (URISyntaxException e) {
			logFailure("Endpoint is not a valid URI", args("endpoint", resourceUrl, "cause", e.getMessage()));
			return "Endpoint " + resourceUrl + " is not a valid URI - " + e.getMessage();
		}
		if (target == null) {
			logFailure("Endpoint has no host", args("endpoint", resourceUrl));
			return "Endpoint " + resourceUrl + " has no host";
		}
		String host = target.getHostName();
		int port = target.getPort() == -1 ? HTTPS_PORT : target.getPort();

		SSLConnectionSocketFactory socketFactory;
		try {
			socketFactory = createSocketFactory(env);
		} catch (GeneralSecurityException | IOException e) {
			throw error("Error creating TLS client", e);
		}

		TestLockManager lockManager = getLockManager();
		boolean releaseLock = lockManager != null && env.getLock().isHeldByCurrentThread();
		if (releaseLock) {
			lockManager.releaseLock();
		}
		try {
			performHandshake(socketFactory, host, port);
		} catch (IOException e) {
			logFailure("TLS handshake with the endpoint failed", args("endpoint", resourceUrl, "cause", e.getMessage()));
			return "TLS handshake with " + resourceUrl + " failed - " + e.getMessage();
		} finally {
			if (releaseLock) {
				lockManager.reacquireLock();
			}
		}
		logSuccess("TLS handshake completed, no request was sent to the endpoint", args("endpoint", resourceUrl));
		return null;
	}

	@Override
	public void setProperties(String testId, TestInstanceEventLog log, ConditionResult conditionResultOnFailure, String... requirements) {
		super.setProperties(testId, log, conditionResultOnFailure, requirements);
		this.eventLog = log;
	}

	protected X509TrustManager createTrustManager() {
		return new TrustChainValidationX509TrustManager(eventLog);
	}

	protected SSLConnectionSocketFactory createSocketFactory(Environment env) throws GeneralSecurityException, IOException {
		TrustManager[] trustManagers = { createTrustManager() };
		return TlsSocketFactoryBuilder.build(new TlsSocketFactoryRequest(env, eventLog, trustManagers, true));
	}

	protected void performHandshake(SSLConnectionSocketFactory socketFactory, String host, int port) throws IOException {
		IOException lastFailure = null;
		for (InetAddress address : InetAddress.getAllByName(host)) {
			try {
				handshakeWith(socketFactory, host, new InetSocketAddress(address, port));
				return;
			} catch (IOException e) {
				lastFailure = e;
			}
		}
		throw lastFailure;
	}

	private void handshakeWith(SSLConnectionSocketFactory socketFactory, String host, InetSocketAddress address) throws IOException {
		try (Socket plainSocket = new Socket()) {
			plainSocket.connect(address, TIMEOUT_MILLIS);
			plainSocket.setSoTimeout(TIMEOUT_MILLIS);
			try (SSLSocket tlsSocket = (SSLSocket) socketFactory.createLayeredSocket(plainSocket, host, address.getPort(), null, HttpCoreContext.create())) {
				LOG.debug("TLS handshake completed with {} at {} using {}", host, address, tlsSocket.getSession().getProtocol());
			}
		}
	}

	private List<Pair<HttpMethod, String>> getEndpointList(JsonObject authorisationServer, String versionRegex, List<Pair<HttpMethod, String>> endpointRegexes){
		JsonArray apiResources = authorisationServer.getAsJsonArray("ApiResources");
		List<Pair<HttpMethod, String>> endpointToCallList = new ArrayList<>();

		if (apiResources != null){
			endpointRegexes.forEach((pair) -> {
				HttpMethod method = pair.getFirst();
				String endpointRegex = pair.getSecond();

				for (JsonElement entry : apiResources) {
					JsonObject apiResource = entry.getAsJsonObject();
					if (OIDFJSON.getString(apiResource.get("ApiVersion")).matches(versionRegex)){
						JsonArray apiDiscoveryEndpoints = apiResource.getAsJsonArray("ApiDiscoveryEndpoints");
						for (JsonElement apiEndpoint: apiDiscoveryEndpoints){
							JsonObject apiEndpointObject = apiEndpoint.getAsJsonObject();
							String endpointString = OIDFJSON.getString(apiEndpointObject.get("ApiEndpoint"));
							if (endpointString.matches(endpointRegex)){
								endpointToCallList.add(Pair.of(method, endpointString));
								logSuccess("Successfully found api endpoint: " + endpointString);
							}
						}
					}
				}
			});
		} else {
			throw error("Authorisation Servers does not have any endpoints available");
		}
		if (endpointToCallList.isEmpty()){
			throw error("Unable to locate at least one of the defined endpoints", args("Endpoints Expected", endpointRegexes));
		}
		logSuccess("Validated Authorisation Server contains API endpoint(s) supporting the correct version of the API", args("Endpoints", endpointToCallList));
		return endpointToCallList;
	}

	protected DirectoryRootsService getDirectoryRootsService() {
		return SpringContext.getBean(DirectoryRootsService.class);
	}

	protected abstract List<Pair<HttpMethod, String>> getEndpointRegexes();

	protected abstract String getVersionRegex();
}
