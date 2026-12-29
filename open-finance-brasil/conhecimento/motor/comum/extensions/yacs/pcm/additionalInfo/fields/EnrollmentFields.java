package net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;

/**
 * additionalInfo fields for enrollments (no-redirect journey): enrollment ids, FIDO
 * platform/rp details and risk signals. Each {@code add*} method writes its field(s)
 * through the exchange's guard.
 */
public final class EnrollmentFields {

	public void addEnrollmentId(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "enrollmentId", ex.statusIs2xx(),
			() -> ex.response().path("data", "enrollmentId").string());
	}

	public void addEnrollmentIdFromUri(JsonObject additionalInfo, PcmExchange ex, String url) {
		ex.guard().putOrEmpty(additionalInfo, "enrollmentId", () -> UriIds.urnSegment(url));
	}

	public void addEnrollmentIdFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "enrollmentId", () -> ex.request().path("data", "enrollmentId").string());
	}

	public void addRejectionReasonCodeFromEnrollment(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "rejectionReasonCode", Precondition.allOf(ex.statusIs2xx(), ex.dataFieldIs("status", "REJECTED")),
			() -> ex.response().path("data", "cancellation", "reason", "rejectionReason").string()
				.filter(reason -> !reason.isEmpty()));
	}

	/**
	 * Cancellation details of an enrollment: {@code cancellation.reason} is a oneOf —
	 * {@code revocationReason} or {@code rejectionReason} (single value or array; the first
	 * entry is reported) — plus {@code cancelledFrom}. Fields absent from the data are omitted.
	 */
	private static void addCancellationFromEnrollment(SafeJson data, JsonObject target) {
		SafeJson reason = data.path("cancellation", "reason");
		reason.path("revocationReason").stringOrFirst()
			.ifPresent(code -> target.addProperty("revocationReasonCode", code));
		reason.path("rejectionReason").stringOrFirst()
			.ifPresent(code -> target.addProperty("rejectionReasonCode", code));
		data.path("cancellation", "cancelledFrom").string()
			.ifPresent(cancelledFrom -> target.addProperty("cancelledFrom", cancelledFrom));
	}

	public void addCancellationFromEnrollmentResponseBody(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("enrollmentCancellation", () ->
			addCancellationFromEnrollment(ex.responseData(), info));
	}

	/** PATCH enrollment returns 204 with no body: the cancellation is only in the request; the reason kind implies the status. */
	public void addCancellationFromEnrollmentRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("enrollmentCancellation", () -> {
			addCancellationFromEnrollment(ex.request().path("data"), info);
			if (info.has("rejectionReasonCode")) {
				info.addProperty("status", "REJECTED");
			} else if (info.has("revocationReasonCode")) {
				info.addProperty("status", "REVOKED");
			}
		});
	}

	public void addPlatform(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "platform", () -> ex.request().path("data", "platform").string());
	}

	public void addRp(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "rp", () -> ex.request().path("data", "rp").string());
	}

	public void addAuthenticatorAttachment(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "authenticatorAttachment", () -> ex.request().path("data", "authenticatorAttachment").string());
	}

	public void addRiskSignalsEnumList(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("riskSignalsEnumList", () -> ex.requestBody()
			.flatMap(requestBody -> SafeJson.of(requestBody).path("data").object())
			.ifPresent(data -> {
				JsonArray list = new JsonArray();
				data.keySet().forEach(list::add);
				info.add("riskSignalsEnumList", list);
			}));
	}
}
