package net.openid.conformance.extensions.yacs.pcm;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JWTUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.ParseException;
import java.util.Optional;

public class CreditPortabilityDecorator {

	private static final Logger LOG = LoggerFactory.getLogger(CreditPortabilityDecorator.class);

	static final String CREDIT_PORTABILITY_PREFIX = "/open-banking/credit-portability/";
	private static final String POST_CREDIT_PORTABILITY = "/open-banking/credit-portability/v1/portabilities";
	private static final String GET_CREDIT_PORTABILITY = "/open-banking/credit-portability/v1/portabilities/{portabilityId}";
	private static final String POST_CREDIT_PORTABILITY_PAYMENT = "/open-banking/credit-portability/v1/portabilities/{portabilityId}/payment";
	private static final String PATCH_CREDIT_PORTABILITY = "/open-banking/credit-portability/v1/portabilities/{portabilityId}/cancel";
	private static final String GET_CREDIT_PORTABILITY_ELIGIBILITY = "/open-banking/credit-portability/v1/credit-operations/{contractId}/portability-eligibility";


	public boolean supports(String endpoint) {
		return endpoint != null && endpoint.startsWith(CREDIT_PORTABILITY_PREFIX);
	}

	public void decorate(PcmEvent event, String endpoint, String httpMethod, String url, int statusCode, String responseBody, Environment env) {
		if (shouldExtractCreationDateTime(endpoint, httpMethod)) {
			event.setCreationDateTime(extractFieldFromResponse(event, responseBody, statusCode, "creationDateTime"));
		}

		if (shouldExtractPortabilityId(endpoint, httpMethod)) {
			String portabilityId = extractFieldFromResponse(event, responseBody, statusCode, "portabilityId");
			event.setPortabilityId(portabilityId);
			// only a well-formed body genuinely "missing" the field; a malformed body already logged UNEXPECTED_FORMAT
			if (portabilityId == null && "POST".equals(httpMethod) && endpoint.equals(POST_CREDIT_PORTABILITY)
					&& statusCode >= 200 && statusCode < 300 && isWellFormed(responseBody)) {
				LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_MISSING_FIELD, event,
					"credit-portability create (2xx) response missing data.portabilityId"));
			}
		}

		if (shouldExtractCreditPortabilityStatus(endpoint, httpMethod)) {
			event.setCreditPortabilityStatus(extractFieldFromResponse(event, responseBody, statusCode, "status"));
		}

		if (shouldExtractStatusUpdateDateTime(endpoint, httpMethod)) {
			event.setStatusUpdateDateTime(extractFieldFromResponse(event, responseBody, statusCode, "statusUpdateDateTime"));
		}

		if (shouldExtractPortabilityIdFromUri(endpoint, httpMethod)) {
			event.setPortabilityId(extractPortabilityIdFromPatchUrl(url));
		}

		if (shouldExtractCreditPortabilityRejection(endpoint, httpMethod)) {
			extractRejection(event, httpMethod, responseBody, statusCode);
		}

		if (shouldExtractConsentIdForPortability(endpoint, httpMethod, statusCode)) {
			String consentId = extractFieldFromResponse(event, responseBody, statusCode, "consentId");
			if (consentId == null) {
				consentId = env.getString("consent_id");
			}
			if (consentId == null) {
				consentId = Optional.ofNullable(env.getElementFromObject("config", "resource.consentId"))
					.map(OIDFJSON::getString)
					.orElse(null);
			}
			if (consentId != null) {
				event.setConsentId(consentId);
			}
		}

		if (statusCode >= 400) {
			event.setErrorCode(extractFirstErrorCodeFromResponse(event, responseBody));
		}
	}

	static boolean isWellFormed(String responseBody) {
		if (responseBody == null || responseBody.isEmpty()) {
			return false;
		}
		try {
			if (BodyExtractor.isJwt(responseBody)) {
				return JWTUtil.jwtStringToJsonObjectForEnvironment(responseBody) != null;
			}
			return JsonParser.parseString(responseBody).isJsonObject();
		} catch (ParseException | JsonSyntaxException e) {
			return false;
		}
	}

	private static String extractFieldFromResponse(PcmEvent event, String responseBody, int statusCode, String field) {
		if (responseBody == null || responseBody.isEmpty() || statusCode < 200 || statusCode >= 300) {
			return null;
		}

		try {
			JsonObject responseObject;
			if (BodyExtractor.isJwt(responseBody)) {
				JsonObject jwt = JWTUtil.jwtStringToJsonObjectForEnvironment(responseBody);
				responseObject = jwt.getAsJsonObject("claims");
			} else {
				responseObject = JsonParser.parseString(responseBody).getAsJsonObject();
			}

			return Optional.ofNullable(responseObject.getAsJsonObject("data"))
				.flatMap(d -> Optional.ofNullable(d.get(field)))
				.map(OIDFJSON::getString)
				.orElse(null);
		} catch (ParseException | RuntimeException e) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_UNEXPECTED_FORMAT, event,
				"failed to parse credit-portability response extracting field '" + field + "': " + e.getClass().getSimpleName()), e);
			return null;
		}
	}

	private static String extractFirstErrorCodeFromResponse(PcmEvent event, String responseBody) {
		if (responseBody == null || responseBody.isEmpty()) {
			return null;
		}
		try {
			JsonObject root;
			if (BodyExtractor.isJwt(responseBody)) {
				JsonObject jwt = JWTUtil.jwtStringToJsonObjectForEnvironment(responseBody);
				root = jwt.has("claims") ? jwt.getAsJsonObject("claims") : jwt;
			} else {
				root = JsonParser.parseString(responseBody).getAsJsonObject();
			}
			if (root == null || !root.has("errors") || !root.get("errors").isJsonArray()) {
				return null;
			}
			JsonArray errorsArray = root.getAsJsonArray("errors");
			if (errorsArray.isEmpty()) {
				return null;
			}
			return Optional.ofNullable(errorsArray.get(0).getAsJsonObject().get("code"))
				.map(OIDFJSON::getString)
				.orElse(null);
		} catch (ParseException | RuntimeException e) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_UNEXPECTED_FORMAT, event,
				"failed to parse credit-portability response extracting error codes: " + e.getClass().getSimpleName()), e);
			return null;
		}
	}

	private void extractRejection(PcmEvent event, String httpMethod, String responseBody, int statusCode) {
		String rejectedBy = null;
		String reason = null;
		try {
			JsonObject jwt = JWTUtil.jwtStringToJsonObjectForEnvironment(responseBody);
			JsonObject responseObject = jwt != null ? jwt.getAsJsonObject("claims") : null;
			JsonObject data = responseObject != null ? responseObject.getAsJsonObject("data") : null;

			if (httpMethod.equals("GET") && data != null && data.has("rejection")) {
				rejectedBy = OIDFJSON.getString(data.getAsJsonObject("rejection").get("rejectedBy"));
			} else if (httpMethod.equals("PATCH")) {
				rejectedBy = extractFieldFromResponse(event, responseBody, statusCode, "rejectedBy");
			}
			event.setRejectedBy(rejectedBy);

			if (rejectedBy != null && rejectedBy.equals("CREDORA") && data != null) {
				reason = OIDFJSON.getString(data.getAsJsonObject("statusReason").get("reasonType"));
			} else if (rejectedBy != null && rejectedBy.equals("PROPONENTE") && data != null) {
				reason = OIDFJSON.getString(data.getAsJsonObject("reason").get("type"));
			} else if (rejectedBy != null && rejectedBy.equals("USUARIO")) {
				reason = "CANCELADO_PELO_CLIENTE";
			}
		} catch (ParseException | RuntimeException e) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_UNEXPECTED_FORMAT, event,
				"failed to extract credit-portability rejection: " + e.getClass().getSimpleName()), e);
		}
		event.setRejectionReason(reason);
	}

	private boolean shouldExtractCreationDateTime(String endpoint, String httpMethod) {
		return ("POST".equals(httpMethod) && endpoint.equals(POST_CREDIT_PORTABILITY))
			|| ("GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY));
	}

	private boolean shouldExtractPortabilityId(String endpoint, String httpMethod) {
		return ("POST".equals(httpMethod) && (endpoint.equals(POST_CREDIT_PORTABILITY))
			|| endpoint.equals(POST_CREDIT_PORTABILITY_PAYMENT))
			|| ("GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY));
	}

	private boolean shouldExtractCreditPortabilityStatus(String endpoint, String httpMethod) {
		return ("POST".equals(httpMethod) && endpoint.equals(POST_CREDIT_PORTABILITY))
			|| ("GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY));
	}

	private boolean shouldExtractStatusUpdateDateTime(String endpoint, String httpMethod) {
		return "GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY);
	}

	private boolean shouldExtractPortabilityIdFromUri(String endpoint, String httpMethod) {
		return ("PATCH".equals(httpMethod) && endpoint.equals(PATCH_CREDIT_PORTABILITY));
	}

	private boolean shouldExtractCreditPortabilityRejection(String endpoint, String httpMethod) {
		return ("PATCH".equals(httpMethod) && endpoint.equals(PATCH_CREDIT_PORTABILITY))
			|| ("GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY));
	}

	private boolean shouldExtractConsentIdForPortability(String endpoint, String httpMethod, int statusCode) {
		return statusCode >= 200 && statusCode < 300
			&& (("POST".equals(httpMethod) && endpoint.equals(POST_CREDIT_PORTABILITY))
			|| ("GET".equals(httpMethod) && endpoint.equals(GET_CREDIT_PORTABILITY_ELIGIBILITY)));
	}

	public static String extractPortabilityIdFromPatchUrl(String url) {
		String[] segments = url.split("/");
		return segments[segments.length - 2];
	}
}
