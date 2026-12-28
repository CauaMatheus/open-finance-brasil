package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CallAuthorizationEndpointConcurrentlyWithRequestUri extends CallAuthorizationEndpointWithRequestUri {

	public static final String RESPONSES_KEY = "fapi_br_concurrent_authorization_endpoint_responses";
	public static final String DISPATCH_SKEW_KEY = "fapi_br_concurrent_requests_dispatch_skew_ms";

	private static final int REQUEST_COUNT = 2;
	private static final long DISPATCH_TIMEOUT_SECONDS = 30;
	private static final long CALL_TIMEOUT_SECONDS = 120;

	public static final long MAXIMUM_DISPATCH_SKEW_MILLIS = 1000;

	@Override
	@PreEnvironment(strings = "redirect_to_authorization_endpoint")
	public Environment evaluate(Environment env) {

		String authorizationUrl = env.getString("redirect_to_authorization_endpoint");
		URI authorizationUri = toUri(authorizationUrl);

		ExecutorService executor = Executors.newFixedThreadPool(REQUEST_COUNT);
		CountDownLatch readyToSend = new CountDownLatch(REQUEST_COUNT);
		List<Long> dispatchedAtNanos = Collections.synchronizedList(new ArrayList<>());
		JsonArray responses = new JsonArray();

		try {
			Callable<JsonObject> call = () -> {
				RestTemplate restTemplate = buildRestTemplate(env);

				readyToSend.countDown();
				if (!readyToSend.await(DISPATCH_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
					throw new IllegalStateException("The concurrent requests could not be lined up within "
						+ DISPATCH_TIMEOUT_SECONDS + " seconds");
				}

				dispatchedAtNanos.add(System.nanoTime());
				return exchange(restTemplate, authorizationUri, authorizationUrl);
			};

			Future<JsonObject> first = executor.submit(call);
			Future<JsonObject> second = executor.submit(call);

			responses.add(awaitResponse(first));
			responses.add(awaitResponse(second));
		} finally {
			executor.shutdownNow();
		}

		long dispatchSkewMillis = dispatchSkewMillis(dispatchedAtNanos);

		if (dispatchSkewMillis > MAXIMUM_DISPATCH_SKEW_MILLIS) {
			throw error("The two requests to the authorization endpoint were not sent close enough together to " +
					"count as concurrent, so this test could not reproduce the scenario it exists to check. " +
					"Sequential requests would not prove it.",
				args("dispatch_skew_ms", dispatchSkewMillis, "maximum_ms", MAXIMUM_DISPATCH_SKEW_MILLIS));
		}

		env.putObject(RESPONSES_KEY, wrap(responses));
		env.putLong(DISPATCH_SKEW_KEY, dispatchSkewMillis);

		logSuccess("Issued two concurrent requests to the authorization endpoint with the same request_uri",
			args("responses", responses, "dispatch_skew_ms", dispatchSkewMillis));

		return env;
	}

	private long dispatchSkewMillis(List<Long> dispatchedAtNanos) {
		synchronized (dispatchedAtNanos) {
			if (dispatchedAtNanos.size() != REQUEST_COUNT) {
				throw error("Could not establish when the concurrent requests were sent, so whether they " +
						"overlapped is unknown",
					args("sends_recorded", dispatchedAtNanos.size(), "expected", REQUEST_COUNT));
			}
			return TimeUnit.NANOSECONDS.toMillis(
				Math.abs(dispatchedAtNanos.get(0) - dispatchedAtNanos.get(1)));
		}
	}

	private JsonObject awaitResponse(Future<JsonObject> future) {
		try {
			return future.get(CALL_TIMEOUT_SECONDS, TimeUnit.SECONDS);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw error("Interrupted while waiting for the concurrent authorization endpoint requests", e);
		} catch (ExecutionException | TimeoutException e) {
			throw error("One of the concurrent authorization endpoint requests did not complete", e);
		}
	}

	private JsonObject wrap(JsonArray responses) {
		JsonObject wrapper = new JsonObject();
		wrapper.add("responses", responses);
		return wrapper;
	}

	private JsonObject exchange(RestTemplate restTemplate, URI authorizationUri, String authorizationUrl) {

		ResponseEntity<String> response;
		try {
			response = restTemplate.exchange(authorizationUri, HttpMethod.GET,
				authorizationEndpointEntity(), String.class);
		} catch (RestClientException e) {
			throw error("Call to the authorization endpoint failed", e,
				args("authorization_endpoint_url", authorizationUrl));
		}

		JsonObject result = convertJsonResponseForEnvironment(AUTHORIZATION_ENDPOINT_NAME, response, true);
		String location = response.getHeaders().getFirst("Location");
		if (location != null) {
			result.addProperty("location", location);
		}
		JsonObject authorizationResponse = parseAuthorizationResponse(location);
		addErrorFromResponseBody(result, authorizationResponse);
		if (authorizationResponse.has(ERROR_FIELD)) {
			result.add(ERROR_FIELD, authorizationResponse.get(ERROR_FIELD));
		}
		return result;
	}
}
