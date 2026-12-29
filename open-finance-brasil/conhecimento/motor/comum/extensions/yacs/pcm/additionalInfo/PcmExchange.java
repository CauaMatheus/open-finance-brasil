package net.openid.conformance.extensions.yacs.pcm.additionalInfo;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.util.JWTUtil;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Everything a handler reads about one intercepted HTTP exchange: status code, request headers
 * and URI, the parsed response body, the lazily parsed request body, and the per-exchange
 * {@link ExtractionGuard}. Handlers themselves stay stateless. Construction never throws — an
 * unparseable response body becomes an empty object plus a recorded issue so a report can still
 * be sent to PCM. Also hosts the generic {@link Precondition} factories.
 */
public final class PcmExchange {

	private static final Logger LOG = LoggerFactory.getLogger(PcmExchange.class);

	private final int statusCode;
	private final ClassicHttpRequest request;
	private final ExtractionGuard guard;
	private final JsonObject responseBody;
	private final boolean responseUnparseable;

	private boolean requestBodyParsed;
	private Optional<JsonObject> requestBodyCache = Optional.empty();

	public PcmExchange(int statusCode, String responseBodyString, ClassicHttpRequest request, String ownerLabel) {
		this.statusCode = statusCode;
		this.request = request;
		this.guard = new ExtractionGuard(ownerLabel);

		JsonObject parsed = new JsonObject();
		boolean unparseable = false;
		if (responseBodyString == null || responseBodyString.isEmpty()) {
			LOG.info("PcmExchange[{}]: no response body to parse", ownerLabel);
		} else {
			try {
				if (BodyExtractor.isJwt(responseBodyString)) {
					JsonObject claims = JWTUtil.jwtStringToJsonObjectForEnvironment(responseBodyString).getAsJsonObject("claims");
					if (claims != null) {
						parsed = claims;
					} else {
						unparseable = true;
						guard.recordIssue("response body", "JWT has no claims");
					}
				} else {
					parsed = JsonParser.parseString(responseBodyString).getAsJsonObject();
				}
			} catch (ParseException | JsonParseException | IllegalStateException e) {
				// Body is not valid JSON/JWT (e.g. malformed JWT, plain-text error page, top-level array)
				unparseable = true;
				guard.recordIssue("response body", "could not be parsed (status " + statusCode + "): "
					+ e.getClass().getSimpleName() + ": " + e.getMessage());
				LOG.warn("PcmExchange[{}]: response body could not be parsed (status {}), using empty object so report can still be sent to PCM: {}",
					ownerLabel, statusCode, e.getMessage());
			}
		}
		this.responseBody = parsed;
		this.responseUnparseable = unparseable;
	}

	public int statusCode() {
		return statusCode;
	}

	/** Cursor over the parsed response body; an empty-object cursor when the body was absent or unparseable. */
	public SafeJson response() {
		return SafeJson.of(responseBody);
	}

	public SafeJson responseData() {
		return response().path("data");
	}

	/** The response {@code data} object; empty when {@code data} is absent or an array (e.g. list responses). */
	public Optional<JsonObject> responseDataObject() {
		return responseData().object();
	}

	public boolean responseUnparseable() {
		return responseUnparseable;
	}

	// Precondition factories: verdicts about this exchange's evidence. See Precondition.Result.

	public Precondition statusIs2xx() {
		return () -> statusCode >= 200 && statusCode < 300 ? Precondition.Result.APPLIES : Precondition.Result.SKIP;
	}

	public Precondition statusIs(int code) {
		return () -> statusCode == code ? Precondition.Result.APPLIES : Precondition.Result.SKIP;
	}

	public Precondition statusNot4xx5xx() {
		return () -> statusCode >= 400 && statusCode < 600 ? Precondition.Result.SKIP : Precondition.Result.APPLIES;
	}

	/** APPLIES when the response data field matches one of the values (case-insensitive); SKIP on a trusted mismatch; UNDECIDABLE when the field cannot be read. */
	public Precondition dataFieldIs(String field, String... values) {
		return () -> {
			Optional<String> actual = responseData().firstIfArray().path(field).stringOrFirst();
			if (actual.isEmpty()) {
				return Precondition.Result.UNDECIDABLE;
			}
			return Arrays.stream(values).anyMatch(v -> v.equalsIgnoreCase(actual.get()))
				? Precondition.Result.APPLIES : Precondition.Result.SKIP;
		};
	}

	/** For optional response structures: APPLIES when the data object has the field, SKIP when the body parsed fine without it. */
	public Precondition dataHas(String field) {
		return () -> {
			if (responseUnparseable) {
				return Precondition.Result.UNDECIDABLE;
			}
			return responseData().firstIfArray().has(field)
				? Precondition.Result.APPLIES : Precondition.Result.SKIP;
		};
	}

	/** Single, memoized parse of the request entity; empty on a null request/entity or an unparseable body. */
	public Optional<JsonObject> requestBody() {
		if (!requestBodyParsed) {
			requestBodyCache = parseRequestBody();
			requestBodyParsed = true;
		}
		return requestBodyCache;
	}

	/** Cursor over {@link #requestBody()}; an empty cursor when the request body is absent. */
	public SafeJson request() {
		return requestBody().map(SafeJson::of).orElse(SafeJson.empty());
	}

	private Optional<JsonObject> parseRequestBody() {
		if (request == null) {
			return Optional.empty();
		}
		HttpEntity entity = request.getEntity();
		if (entity == null) {
			return Optional.empty();
		}
		try {
			String s;
			try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
				entity.writeTo(baos);
				s = baos.toString(StandardCharsets.UTF_8);
			}
			if (s == null || s.isEmpty()) {
				return Optional.empty();
			}
			if (BodyExtractor.isJwt(s)) {
				JsonObject jwt = JWTUtil.jwtStringToJsonObjectForEnvironment(s);
				return Optional.ofNullable(jwt.getAsJsonObject("claims"));
			}
			return Optional.of(JsonParser.parseString(s).getAsJsonObject());
		} catch (IOException | ParseException | JsonSyntaxException | UnsupportedOperationException e) {
			LOG.error("PcmExchange: request-body parse error: {}", e.getMessage(), e);
			return Optional.empty();
		}
	}

	public Optional<String> bearerToken() {
		return header("Authorization").flatMap(auth -> {
			// the auth scheme is case-insensitive (RFC 7235)
			if (auth.regionMatches(true, 0, "Bearer ", 0, 7)) {
				String token = auth.substring(7).trim();
				if (!token.isEmpty()) {
					return Optional.of(token);
				}
			}
			return Optional.empty();
		});
	}

	public Optional<String> header(String name) {
		if (request == null || name == null) {
			return Optional.empty();
		}
		return Optional.ofNullable(request.getFirstHeader(name)).map(Header::getValue);
	}

	public String requestUri() {
		if (request == null) {
			return "";
		}
		try {
			return request.getUri().toString();
		} catch (URISyntaxException e) {
			return "";
		}
	}

	public ExtractionGuard guard() {
		return guard;
	}

	public List<String> issues() {
		return guard.issues();
	}
}
