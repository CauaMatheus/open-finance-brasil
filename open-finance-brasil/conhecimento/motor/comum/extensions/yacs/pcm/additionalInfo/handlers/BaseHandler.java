package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields.AutomaticPaymentFields;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields.ConsentFields;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields.EnrollmentFields;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields.PaymentFields;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;
import java.util.EnumMap;
import java.util.List;
import java.util.Optional;

public abstract class BaseHandler {
	private static final Logger LOG = LoggerFactory.getLogger(BaseHandler.class);

	protected final ServerInfoTemplate serverInfoTemplate;

	protected final PaymentFields payments = new PaymentFields();
	protected final AutomaticPaymentFields automaticPayments = new AutomaticPaymentFields();
	protected final ConsentFields consents = new ConsentFields();
	protected final EnrollmentFields enrollments = new EnrollmentFields();

	public BaseHandler(ServerInfoTemplate serverInfoTemplate) {
		this.serverInfoTemplate = serverInfoTemplate;
		LOG.info("Instantiated handler: {}", getClass().getSimpleName());
	}

	public abstract void handle(JsonObject additionalInfo, PcmExchange exchange);
	public abstract List<String> getDecoratedEndpoints();
	public abstract HttpMethod getMethod();

	// Domain-specific precondition factories; the generic evidence preconditions live on PcmExchange.

	/** APPLIES for user-bound grants (authorization_code / refresh_token); SKIP for other trusted grant types. */
	protected Precondition userGrant(Environment env) {
		return () -> {
			String grantType = env.getString("token_endpoint_request_form_parameters", "grant_type");
			if (grantType == null) {
				return Precondition.Result.UNDECIDABLE;
			}
			return "authorization_code".equals(grantType) || "refresh_token".equals(grantType)
				? Precondition.Result.APPLIES : Precondition.Result.SKIP;
		};
	}

	/** SKIP when this flow's env id is absent but the alternative id exists (e.g. enrollment flows have no consentId). */
	protected Precondition envIdApplies(Environment env, String idKey, String alternativeIdKey) {
		return () -> env.getString(idKey) == null && env.getString(alternativeIdKey) != null
			? Precondition.Result.SKIP : Precondition.Result.APPLIES;
	}

	protected void addTokenId(JsonObject info, PcmExchange ex, String pcmTokenIdPepper) {
		ex.guard().putOrEmpty(info, "tokenId", ex.statusNot4xx5xx(), () -> ex.bearerToken()
			.map(token -> hashTokenId(token, pcmTokenIdPepper)));
	}

	protected void addTokenIdFromResponse(JsonObject info, PcmExchange ex, String tokenField, String pcmTokenIdPepper) {
		ex.guard().putOrEmpty(info, "tokenId", ex.statusIs2xx(), () -> ex.response().path(tokenField).string()
			.map(token -> hashTokenId(token, pcmTokenIdPepper)));
	}

	protected void addWebhookEnable(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "webhookEnable", "FALSE", () -> ex.requestBody()
			.map(body -> SafeJson.of(body).path("webhook_uris").array()
				.map(uris -> !uris.isEmpty()).orElse(false) ? "TRUE" : "FALSE"));
	}

	protected void addNfcPayment(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "nfcPayment", "FALSE",
			() -> ex.header("x-bcb-nfc").map(nfc -> "true".equalsIgnoreCase(nfc) ? "TRUE" : "FALSE"));
	}

	protected void addAuthorisationFlowIntent(JsonObject info, PcmExchange ex, Environment env) {
		ex.guard().putOrDefault(info, "authorisationFlowIntent", "HYBRID_FLOW",
			() -> Optional.ofNullable(env.getString("authorisation_flow_intent")));
	}

	/** SHA-256 of {@code accessToken + pepper} truncated to 9 bytes, Base64URL-encoded: a stable pseudonymous token id. */
	public static String hashTokenId(String accessToken, String pepper) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			String input = accessToken + pepper;
			byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

			byte[] truncated = Arrays.copyOf(hashBytes, 9);
			return Base64.getUrlEncoder().withoutPadding().encodeToString(truncated);
		} catch (NoSuchAlgorithmException e) {
			LOG.error("SHA-256 algorithm not available", e);
			return null;
		}
	}

	protected void addGrantType(JsonObject info, PcmExchange ex, Environment env) {
		ex.guard().putOrEmpty(info, "grantType", () -> Optional.ofNullable(env.getString("token_endpoint_request_form_parameters", "grant_type"))
			.map(grantType -> grantType.toUpperCase().replace("-", "_")));
	}

	protected void addConsentIdIfApplicable(JsonObject info, PcmExchange ex, Environment env) {
		ex.guard().putOrEmpty(info, "consentId",
			Precondition.allOf(ex.statusNot4xx5xx(), userGrant(env), envIdApplies(env, "consent_id", "enrollment_id")),
			() -> Optional.ofNullable(env.getString("consent_id")));
	}

	protected void addEnrollmentIdIfApplicable(JsonObject info, PcmExchange ex, Environment env) {
		ex.guard().putOrEmpty(info, "enrollmentId",
			Precondition.allOf(ex.statusNot4xx5xx(), userGrant(env), envIdApplies(env, "enrollment_id", "consent_id")),
			() -> Optional.ofNullable(env.getString("enrollment_id")));
	}

	protected void addPersonType(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "personType", "PF",
			() -> ex.responseDataObject().map(ConsentFields::personTypeOf));
	}

	// automatic-payments vocabulary (EnumPaymentPersonType), unlike the PF/PJ used elsewhere
	protected void addPersonTypeFromBusinessEntity(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "personType", ex.statusIs2xx(),
			() -> ex.responseDataObject().map(d -> d.has("businessEntity") ? "PESSOA_JURIDICA" : "PESSOA_NATURAL"));
	}

	protected void addPersonTypeFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "personType", "PF", () -> ex.request().path("data").object()
			.map(ConsentFields::personTypeOf));
	}

	protected void addCompanyProfileInfo(JsonObject info) {
		JsonObject companyProfileInfo = new JsonObject();
		companyProfileInfo.addProperty("naturezaJuridica", "0000");
		companyProfileInfo.addProperty("porteEmpresa", "00");
		info.add("companyProfileInfo", companyProfileInfo);
	}

	protected void addStatus(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "status", ex.statusIs2xx(),
			() -> ex.response().path("data", "status").string());
	}

	protected void addAuthorisationFlow(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "authorisationFlow", "HYBRID_FLOW",
			() -> ex.responseData().firstIfArray().path("authorisationFlow").stringOrFirst());
	}

	protected void addErrorCodes(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("errorCodes", () -> {
			JsonArray errors = new JsonArray();
			if (ex.statusCode() >= 400) {
				ex.response().path("errors").elements().forEach(e ->
					e.path("code").string().ifPresent(errors::add));
			}
			info.add("errorCodes", errors);
		});
	}

	protected void addClientIp(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "clientIp", () -> Optional.ofNullable(serverInfoTemplate.getServerInfo().get("external_ip"))
			.map(String::trim));
	}

	private enum ResourceStatus {
		AVAILABLE("available"),
		UNAVAILABLE("unavailable"),
		TEMPORARILY_UNAVAILABLE("temporarilyUnavailable"),
		PENDING_AUTHORISATION("pendingAuthorisation");

		final String outKey;
		ResourceStatus(String outKey) { this.outKey = outKey; }
	}

	protected void addResourceStatusSummary(JsonObject info, PcmExchange ex) {
		if (ex.statusIs(200).evaluate() == Precondition.Result.SKIP) {
			return;
		}
		ex.guard().isolate("statusSummary", () -> {
			EnumMap<ResourceStatus, Integer> counts = new EnumMap<>(ResourceStatus.class);
			for (ResourceStatus s : ResourceStatus.values()) {
				counts.put(s, 0);
			}

			ex.responseData().elements().forEach(element ->
				element.path("status").string().ifPresent(statusValue -> {
					try {
						ResourceStatus status = ResourceStatus.valueOf(statusValue);
						counts.put(status, counts.get(status) + 1);
					} catch (IllegalArgumentException ignored) {
					}
				}));

			JsonObject summary = new JsonObject();
			for (ResourceStatus status : ResourceStatus.values()) {
				summary.addProperty(status.outKey, String.valueOf(counts.get(status)));
			}
			info.add("statusSummary", summary);
		});
	}

}
