package net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

/**
 * additionalInfo fields for Pix payments: status, local instrument, rejection reasons,
 * references and payment lists. Each {@code add*} method writes its field(s) through
 * the exchange's guard.
 */
public final class PaymentFields {

	private static final Logger LOG = LoggerFactory.getLogger(PaymentFields.class);

	public void addPaymentRejectionReasonCode(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "rejectionReasonCode", Precondition.allOf(ex.statusNot4xx5xx(), ex.dataFieldIs("status", "RJCT", "REJECTED")),
			() -> ex.responseData().path("rejectionReason", "code").string());
	}

	public void addPaymentStatus(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "status", ex.statusIs2xx(),
			() -> ex.responseData().firstIfArray().path("status").stringOrFirst());
	}

	/** PATCH pix-by-consent: a 2xx cancellation response may carry no status; default it to CANC. */
	public void addPaymentStatusOrCancelled(JsonObject info, PcmExchange ex) {
		if (ex.statusCode() < 200 || ex.statusCode() >= 300) {
			return;
		}
		ex.guard().putOrDefault(info, "status", "CANC",
			() -> ex.responseData().firstIfArray().path("status").stringOrFirst());
	}

	public void addPaymentRejectionReasonDetail(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "rejectionReasonDetail", Precondition.allOf(ex.statusNot4xx5xx(), ex.dataFieldIs("status", "RJCT", "REJECTED")),
			() -> ex.responseData().path("rejectionReason", "detail").stringOrFirst());
	}

	public void addLocalInstrument(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "localInstrument", ex.statusNot4xx5xx(),
			() -> ex.response().path("data", "localInstrument").string());
	}

	public void addLocalInstrumentForPost(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "localInstrument", () -> requestLocalInstrument(ex));
	}

	public void addAutoLocalInstrument(JsonObject info) {
		if (!info.has("localInstrument")) {
			info.addProperty("localInstrument", "AUTO");
		}
	}

	public void addLocalInstrumentFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "localInstrument", () -> requestLocalInstrument(ex));
	}

	private Optional<String> requestLocalInstrument(PcmExchange ex) {
		SafeJson data = ex.request().path("data").firstIfArray();
		// Payment consents / Pix payments: data.payment.details.localInstrument;
		// automatic payments POST recurring-payments / retry: data.localInstrument
		return data.path("payment", "details", "localInstrument").string()
			.or(() -> data.path("localInstrument").string());
	}

	public void addLocalInstrumentFromRequestObject(JsonObject info, PcmExchange ex, JsonObject requestPayload) {
		ex.guard().putOrOmit(info, "localInstrument", () -> SafeJson.of(requestPayload).path("data").firstIfArray()
			.path("payment", "details", "localInstrument").string());
	}

	public void addPaymentDateFromResponseBody(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("paymentDate", () -> {
			if (ex.statusCode() != 201) {
				return;
			}
			ex.response().path("data", "payment", "date").string()
				.or(() -> ex.request().path("data", "payment", "date").string())
				.ifPresent(date -> info.addProperty("paymentDate", date));
		});
	}

	public void addPaymentScheduleFromResponseBody(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("paymentSchedule", () -> {
			if (ex.statusCode() != 201) {
				return;
			}
			// PCM expects paymentSchedule as a JSON string, not a nested object
			Optional<JsonObject> schedule = ex.response().path("data", "payment", "schedule").object()
				.or(() -> ex.request().path("data", "payment", "schedule").object());
			if (schedule.isPresent()) {
				info.addProperty("paymentSchedule", schedule.get().toString());
			} else if (isScheduledConsent(ex)) {
				ex.guard().recordIssue("additionalInfo.paymentSchedule",
					"obligatory schedule missing for a scheduled/recurring consent");
			}
		});
	}

	public void addPaymentTypeFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "paymentType",
			() -> paymentTypeFromConsentData(ex.request().path("data").firstIfArray()));
	}

	/**
	 * Classifies a payment consent from its {@code data} object:
	 * {@code payment.purpose} present (payments v5) → the purpose itself, with
	 * *RECURRENT_SCHEDULED* → RECURRENT and *SINGLE_SCHEDULED* → SCHEDULED;
	 * {@code payment.date} present → IMMEDIATE; {@code payment.schedule.single} → SCHEDULED;
	 * {@code payment.schedule.{weekly,monthly,daily,custom}} → RECURRENT;
	 * {@code recurringConfiguration.automatic} → AUTOMATIC; {@code recurringConfiguration.sweeping}
	 * → SWEEPING; otherwise empty.
	 */
	public static Optional<String> paymentTypeFromConsentData(SafeJson data) {
		Optional<String> purpose = data.path("payment", "purpose").string();
		if (purpose.isPresent()) {
			String paymentType = purpose.get();
			if (paymentType.contains("RECURRENT_SCHEDULED")) {
				return Optional.of("RECURRENT");
			}
			if (paymentType.contains("SINGLE_SCHEDULED")) {
				return Optional.of("SCHEDULED");
			}
			return Optional.of(paymentType);
		}
		if (data.path("payment", "date").exists()) {
			return Optional.of("IMMEDIATE");
		}
		SafeJson schedule = data.path("payment", "schedule");
		if (schedule.has("single")) {
			return Optional.of("SCHEDULED");
		}
		if (schedule.has("weekly") || schedule.has("monthly") || schedule.has("daily") || schedule.has("custom")) {
			return Optional.of("RECURRENT");
		}
		SafeJson recurringConfiguration = data.path("recurringConfiguration");
		if (recurringConfiguration.has("automatic")) {
			return Optional.of("AUTOMATIC");
		}
		if (recurringConfiguration.has("sweeping")) {
			return Optional.of("SWEEPING");
		}
		return Optional.empty();
	}

	private boolean isScheduledConsent(PcmExchange ex) {
		String paymentType = paymentTypeFromConsentData(ex.request().path("data").firstIfArray()).orElse("");
		return "SCHEDULED".equals(paymentType) || "RECURRENT".equals(paymentType);
	}

	/** Overwrites paymentType with the type tracked at consent creation, matched by the report's consentId. */
	public void addPaymentTypeFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().isolate("paymentType", () -> SafeJson.of(info).path("consentId").string()
			.filter(id -> !id.isEmpty())
			.flatMap(id -> TrackedConsent.byId(myConsents, id))
			.map(TrackedConsent::getPaymentType)
			.filter(paymentType -> !paymentType.isEmpty())
			.ifPresent(paymentType -> info.addProperty("paymentType", paymentType)));
	}

	public void addPaymentTypeFromE2EID(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "paymentType", () -> {
			Optional<String> fromResponse = ex.statusCode() >= 200 && ex.statusCode() < 300
				? responseE2eidPaymentType(ex) : Optional.empty();
			return fromResponse.or(() -> ex.request().path("data").firstIfArray().path("endToEndId").string()
				.flatMap(this::determinePaymentTypeFromE2EID));
		});
	}

	private Optional<String> responseE2eidPaymentType(PcmExchange ex) {
		return ex.responseData().firstIfArray().path("endToEndId").string()
			.flatMap(this::determinePaymentTypeFromE2EID);
	}

	public Optional<String> determinePaymentTypeFromE2EID(String endToEndId) {
		if (endToEndId == null || endToEndId.length() < 21) {
			LOG.warn("Handler {}: Invalid endToEndId format: {}", getClass().getSimpleName(), endToEndId);
			return Optional.empty();
		}

		try {
			// Extract date portion (positions 9-16, format yyyyMMdd)
			String datePortion = endToEndId.substring(9, 17);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
			LocalDate e2eDate = LocalDate.parse(datePortion, formatter);

			LocalDate todayInBrazil = LocalDate.now(ZoneId.of("America/Sao_Paulo"));

			return Optional.of(e2eDate.isAfter(todayInBrazil) ? "SCHEDULED" : "IMMEDIATE");
		} catch (DateTimeParseException e) {
			LOG.warn("Handler {}: Failed to parse date from endToEndId: {}", getClass().getSimpleName(), endToEndId, e);
			return Optional.empty();
		}
	}

	public void addPaymentListFromResponseBody(JsonObject info, PcmExchange ex) {
		addPaymentListFromResponseBody(info, ex, false);
	}

	public void addPaymentListFromResponseBody(JsonObject info, PcmExchange ex, boolean isRecurring) {
		ex.guard().isolate("paymentList", () -> buildPaymentListFromResponseBody(info, ex, isRecurring));
	}

	private void buildPaymentListFromResponseBody(JsonObject info, PcmExchange ex, boolean isRecurring) {
		if (ex.statusCode() < 200 || ex.statusCode() >= 300) {
			return;
		}
		List<SafeJson> items = ex.responseData().elements();
		if (items.isEmpty()) {
			return;
		}

		String idField = isRecurring ? "recurringPaymentId" : "paymentId";
		String consentIdField = isRecurring ? "recurringConsentId" : "consentId";

		JsonArray paymentList = new JsonArray();
		for (SafeJson item : items) {
			JsonObject itemData = item.object().orElse(null);
			if (itemData == null) {
				continue;
			}
			JsonObject paymentItem = new JsonObject();

			item.path(idField).string().ifPresent(id -> {
				paymentItem.addProperty("paymentId", id);
				if (isRecurring) {
					paymentItem.addProperty("recurringPaymentId", id);
				}
			});
			item.path(consentIdField).string().ifPresent(id -> {
				paymentItem.addProperty("consentId", id);
				if (isRecurring) {
					paymentItem.addProperty("recurringConsentId", id);
				}
			});
			item.path("statusUpdateDateTime").string().ifPresent(dt -> paymentItem.addProperty("statusUpdateDateTime", dt));
			item.path("status").string().ifPresent(status -> paymentItem.addProperty("status", status));
			item.path("localInstrument").string().ifPresent(li -> paymentItem.addProperty("localInstrument", li));

			addCancellationFromDataToTarget(itemData, paymentItem);

			paymentItem.addProperty("rejectionReasonCode", item.path("rejectionReason", "code").string().orElse(""));
			paymentItem.addProperty("rejectionReasonDetail", item.path("rejectionReason", "detail").string().orElse(""));

			if (isRecurring) {
				item.path("paymentReference").string().ifPresent(pr -> paymentItem.addProperty("paymentReference", pr));
			}

			paymentList.add(paymentItem);
		}

		info.add("paymentList", paymentList);
	}

	/** Spec: a payment-list report mirrors the first item's fields at the top level of additionalInfo. */
	public void mirrorFirstPaymentListItemToTopLevel(JsonObject info) {
		JsonArray paymentList = info.getAsJsonArray("paymentList");
		if (paymentList == null || paymentList.isEmpty() || !paymentList.get(0).isJsonObject()) {
			return;
		}
		JsonObject firstItem = paymentList.get(0).getAsJsonObject();
		for (String key : List.of("status", "localInstrument", "recurringPaymentId",
			"cancellationReason", "cancelledFrom", "paymentReference")) {
			if (firstItem.has(key)) {
				info.add(key, firstItem.get(key));
			}
		}
		String status = SafeJson.of(firstItem).path("status").string().orElse("");
		if ("RJCT".equalsIgnoreCase(status) || "REJECTED".equalsIgnoreCase(status)) {
			for (String key : List.of("rejectionReasonCode", "rejectionReasonDetail")) {
				if (firstItem.has(key)) {
					info.add(key, firstItem.get(key));
				}
			}
		}
	}

	public static void addCancellationFromDataToTarget(JsonObject data, JsonObject target) {
		SafeJson cancellation = SafeJson.of(data).path("cancellation");
		SafeJson reasonCursor = cancellation.path("reason");
		reasonCursor.string()
			.or(() -> reasonCursor.path("rejectionReason").string())
			.or(() -> reasonCursor.path("revocationReason").string())
			.ifPresent(reason -> target.addProperty("cancellationReason", reason));
		cancellation.path("cancelledFrom").string()
			.ifPresent(cancelledFrom -> target.addProperty("cancelledFrom", cancelledFrom));
	}

	public void addCancellationReasonFromResponseBody(JsonObject info, PcmExchange ex) {
		ex.guard().putAllOrEmpty(info,
			Precondition.allOf(ex.statusIs2xx(), ex.dataHas("cancellation")),
			() -> ex.responseDataObject().ifPresent(d -> addCancellationFromDataToTarget(d, info)),
			"cancellationReason", "cancelledFrom");
	}

	public void addPaymentReference(JsonObject info, PcmExchange ex, Precondition applies) {
		ex.guard().putOrEmpty(info, "paymentReference", applies,
			() -> ex.responseData().firstIfArray().path("paymentReference").string());
	}

	public void addPaymentReference(JsonObject info, PcmExchange ex, Precondition applies, List<TrackedConsent> myConsents) {
		ex.guard().putOrEmpty(info, "paymentReference", applies,
			() -> ex.responseData().firstIfArray().path("paymentReference").string()
				.or(() -> SafeJson.of(info).path("recurringConsentId").string()
					.flatMap(id -> TrackedConsent.byId(myConsents, id))
					.map(TrackedConsent::getPaymentReference)
					.filter(pr -> !pr.isEmpty())));
	}

	public void addPaymentReferenceForPostOrPatch(JsonObject info, PcmExchange ex) {
		addPaymentReferenceForPostOrPatch(info, ex, Precondition.ALWAYS);
	}

	public void addPaymentReferenceForPostOrPatch(JsonObject info, PcmExchange ex, Precondition applies) {
		ex.guard().putOrEmpty(info, "paymentReference", applies, () -> {
			Optional<String> fromResponse = ex.response().path("data", "paymentReference").string();
			return fromResponse.or(() -> ex.request().path("data").firstIfArray().path("paymentReference").string());
		});
	}
}
