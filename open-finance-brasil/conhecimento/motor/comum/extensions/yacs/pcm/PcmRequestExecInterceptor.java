package net.openid.conformance.extensions.yacs.pcm;

import org.apache.hc.client5.http.classic.ExecChain;
import org.apache.hc.client5.http.classic.ExecChainHandler;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ConnectionRequestTimeoutException;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.HttpException;
import org.apache.hc.core5.http.NoHttpResponseException;
import org.apache.hc.core5.http.io.entity.BufferedHttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.time.Instant;

/**
 * Wraps the whole HttpClient exec chain, not just the response.
 * A client timeout does not return a success response, so this allows a 408 to be logged from the request info.
 * Also the place the PCM response body is read. Reading it any earlier (e.g.
 * from an HttpResponseInterceptor) can erroneously truncate it and cause a parse error.
 */
public class PcmRequestExecInterceptor implements ExecChainHandler {

	private final PcmEventEmitter emitter;

	public PcmRequestExecInterceptor(PcmEventEmitter emitter) {
		this.emitter = emitter;
	}

	@Override
	public ClassicHttpResponse execute(ClassicHttpRequest request, ExecChain.Scope scope, ExecChain chain)
		throws IOException, HttpException {
		Instant requestStart = Instant.now();
		ClassicHttpResponse response;
		try {
			response = chain.proceed(request, scope);
		} catch (NoHttpResponseException e) {
			// a server closing without a response is how some load balancers refuse a missing or bogus client cert
			if (!emitter.expectsTlsRejection()) {
				emitter.emitTimeoutEvent(request, scope.clientContext, requestStart);
			}
			throw e;
		} catch (SocketTimeoutException | ConnectionRequestTimeoutException e) {
			emitter.emitTimeoutEvent(request, scope.clientContext, requestStart);
			throw e;
		}
		Instant responseReceived = Instant.now();
		try {
			if (emitter.isIgnorable(request, response)) {
				return response;
			}
		} catch (URISyntaxException e) {
			throw new HttpException("Could not parse request URI", e);
		}
		String responseBody;
		try {
			responseBody = readAndRebuffer(response);
		} catch (SocketTimeoutException e) {
			emitter.emitTimeoutEvent(request, scope.clientContext, requestStart);
			throw e;
		}
		emitter.processExchange(request, response, responseBody, scope.clientContext, requestStart, responseReceived);
		return response;
	}

	private static String readAndRebuffer(ClassicHttpResponse response) throws IOException, HttpException {
		HttpEntity entity = response.getEntity();
		if (entity == null) {
			return "";
		}
		BufferedHttpEntity buffered = new BufferedHttpEntity(entity);
		response.setEntity(buffered);
		return EntityUtils.toString(buffered);
	}

}
