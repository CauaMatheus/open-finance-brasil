package net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * additionalInfo fields specific to automatic/recurring payments: the recurring configuration
 * (payment/amount type, interval, minimum amount), rejection/revocation reasons and recurring ids.
 * Each {@code add*} method writes its field(s) through the exchange's guard.
 */
public final class AutomaticPaymentFields {

	/** APPLIES for AUTOMATIC recurring configurations; SKIP for other trusted types (e.g. sweeping). */
	private Precondition automaticConfigPrecondition(Supplier<SafeJson> dataSupplier) {
		return () -> {
			SafeJson data = dataSupplier.get();
			if (!data.isObject()) {
				return Precondition.Result.UNDECIDABLE;
			}
			SafeJson recurringConfiguration = data.path("recurringConfiguration");
			if (recurringConfiguration.has("automatic")) {
				return Precondition.Result.APPLIES;
			}
			return recurringConfiguration.isObject() ? Precondition.Result.SKIP : Precondition.Result.UNDECIDABLE;
		};
	}

	public Precondition automaticConfigInResponse(PcmExchange ex) {
		return automaticConfigPrecondition(ex::responseData);
	}

	public Precondition automaticConfigInRequest(PcmExchange ex) {
		return automaticConfigPrecondition(() -> ex.request().path("data"));
	}

	/** APPLIES when the paymentType already extracted into the report matches; SKIP on a trusted other type; UNDECIDABLE when it could not be determined. */
	public Precondition extractedPaymentTypeIs(JsonObject info, String expected) {
		return () -> SafeJson.of(info).path("paymentType").string()
			.filter(paymentType -> !paymentType.isEmpty())
			.map(paymentType -> expected.equalsIgnoreCase(paymentType) ? Precondition.Result.APPLIES : Precondition.Result.SKIP)
			.orElse(Precondition.Result.UNDECIDABLE);
	}

	public Precondition trackedPaymentTypeIs(JsonObject info, List<TrackedConsent> myConsents, String expected) {
		return () -> SafeJson.of(info).path("recurringConsentId").string()
			.flatMap(id -> TrackedConsent.byId(myConsents, id))
			.map(TrackedConsent::getPaymentType)
			.filter(paymentType -> !paymentType.isEmpty())
			.map(paymentType -> expected.equalsIgnoreCase(paymentType) ? Precondition.Result.APPLIES : Precondition.Result.SKIP)
			.orElse(Precondition.Result.UNDECIDABLE);
	}

	public void addPaymentType(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "paymentType", Precondition.allOf(ex.statusNot4xx5xx(), ex.dataHas("recurringConfiguration")),
			() -> ex.response().path("data", "recurringConfiguration").object()
				.flatMap(rc -> rc.keySet().stream().findFirst())
				.map(String::toUpperCase)
				.filter(paymentType -> !paymentType.isEmpty()));
	}

	public void addAmountType(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.AMOUNT_TYPE,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addHasMinimumAmount(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.HAS_MINIMUM_AMOUNT,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addInterval(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.INTERVAL,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addIsFirstPayment(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.IS_FIRST_PAYMENT,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addReferenceStartDate(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.REFERENCE_START_DATE,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addIsRetryAccepted(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.IS_RETRY_ACCEPTED,
			Precondition.allOf(ex.statusNot4xx5xx(), automaticConfigInResponse(ex)), () -> responseAutomaticConfig(ex));
	}

	public void addRejectionReason(JsonObject info, PcmExchange ex) {
		ex.guard().putAllOrEmpty(info,
			Precondition.allOf(ex.statusNot4xx5xx(), ex.dataFieldIs("status", "REJECTED")),
			() -> {
				SafeJson rejection = ex.response().path("data", "rejection");
				rejection.path("reason", "code").string()
					.ifPresent(code -> info.addProperty("rejectionReasonCode", code));
				rejection.path("reason", "detail").string()
					.ifPresent(detail -> info.addProperty("rejectionReasonDetail", detail));
				rejection.path("rejectedBy").string()
					.ifPresent(rejectedBy -> info.addProperty("rejectedBy", rejectedBy));
				rejection.path("rejectedFrom").string()
					.ifPresent(rejectedFrom -> info.addProperty("rejectedFrom", rejectedFrom));
			},
			"rejectionReasonCode", "rejectionReasonDetail");
	}

	private static void addRevocationFromDataToTarget(JsonObject data, JsonObject target) {
		SafeJson source = SafeJson.of(data);
		if (!"REVOKED".equalsIgnoreCase(source.path("status").string().orElse(""))) {
			return;
		}
		SafeJson reason = source.path("revocation", "reason");
		reason.path("code").string().ifPresent(code -> target.addProperty("revocationReasonCode", code));
		reason.path("detail").string().ifPresent(detail -> target.addProperty("revocationReasonDetail", detail));
	}

	public void addRevocationReason(JsonObject info, PcmExchange ex) {
		ex.guard().putAllOrEmpty(info,
			Precondition.allOf(ex.statusNot4xx5xx(), ex.dataFieldIs("status", "REVOKED")),
			() -> ex.responseDataObject().ifPresent(d -> addRevocationFromDataToTarget(d, info)),
			"revocationReasonCode", "revocationReasonDetail");
	}

	public void addOriginalRecurringPaymentId(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "originalRecurringPaymentId",
			() -> ex.response().path("data", "originalRecurringPaymentId").string());
	}

	public void addRecurringPaymentId(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "recurringPaymentId", ex.statusNot4xx5xx(),
			() -> ex.response().path("data", "recurringPaymentId").string());
	}

	public void addRejectionReasonFromRecurringPayment(JsonObject info, PcmExchange ex) {
		ex.guard().putAllOrEmpty(info,
			Precondition.allOf(ex.statusNot4xx5xx(), ex.dataFieldIs("status", "RJCT")),
			() -> {
				SafeJson rejectionReason = ex.response().path("data", "rejectionReason");
				rejectionReason.path("code").string()
					.ifPresent(code -> info.addProperty("rejectionReasonCode", code));
				rejectionReason.path("detail").string()
					.ifPresent(detail -> info.addProperty("rejectionReasonDetail", detail));
			},
			"rejectionReasonCode", "rejectionReasonDetail");
	}

	public void addAmountTypeFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.AMOUNT_TYPE,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addHasMinimumAmountFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.HAS_MINIMUM_AMOUNT,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addIntervalFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.INTERVAL,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addIsFirstPaymentFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.IS_FIRST_PAYMENT,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addIsRetryAcceptedFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.IS_RETRY_ACCEPTED,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addReferenceStartDateFromRequestBody(JsonObject info, PcmExchange ex) {
		addAutomaticField(info, ex, AutomaticField.REFERENCE_START_DATE,
			automaticConfigInRequest(ex), () -> requestAutomaticConfig(ex));
	}

	public void addOriginalRecurringPaymentIdFromUri(JsonObject additionalInfo, PcmExchange ex, String url) {
		ex.guard().putOrEmpty(additionalInfo, "originalRecurringPaymentId",
			() -> UriIds.segmentAfterRecurringPayments(url));
	}

	public void addRecurringPaymentDate(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("recurringPaymentDate", () -> {
			if (ex.statusCode() != 201) {
				return;
			}
			ex.response().path("data", "date").string()
				.ifPresent(date -> info.addProperty("recurringPaymentDate", date));
		});
	}

	/** Overwrites paymentType with the type tracked at consent creation, matched by the report's recurringConsentId. */
	public void addPaymentTypeFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		addPaymentTypeFromTrackedConsents(info, ex, myConsents, Precondition.ALWAYS);
	}

	public void addPaymentTypeFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents, Precondition precondition) {
		overwritePaymentTypeFromTrackedConsents(info, ex, myConsents, precondition,
			() -> SafeJson.of(info).path("recurringConsentId").string());
	}

	/** Same as {@link #addPaymentTypeFromTrackedConsents} but matched by the request body's recurringConsentId. */
	public void addPaymentTypeFromTrackedConsentsByRequest(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		overwritePaymentTypeFromTrackedConsents(info, ex, myConsents, Precondition.ALWAYS,
			() -> ex.request().path("data", "recurringConsentId").string());
	}

	private void overwritePaymentTypeFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents,
			Precondition precondition, Supplier<Optional<String>> consentId) {
		ex.guard().putOrEmpty(info, "paymentType", precondition, () -> consentId.get()
			.flatMap(id -> TrackedConsent.byId(myConsents, id))
			.map(TrackedConsent::getPaymentType)
			.filter(pt -> !pt.isEmpty()));
	}

	public void addLocalInstrumentFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().putOrEmpty(info, "localInstrument", ex.statusNot4xx5xx(), () -> SafeJson.of(info).path("recurringConsentId").string()
			.flatMap(id -> TrackedConsent.byId(myConsents, id))
			.map(TrackedConsent::getLocalInstrument)
			.filter(li -> !li.isEmpty()));
	}

	public void trackPaymentFields(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().isolate("trackedPaymentFields", () -> SafeJson.of(info).path("recurringConsentId").string()
			.flatMap(id -> TrackedConsent.byId(myConsents, id))
			.ifPresent(consent -> {
				SafeJson.of(info).path("localInstrument").string().filter(li -> !li.isEmpty()).ifPresent(consent::setLocalInstrument);
				SafeJson.of(info).path("paymentReference").string().filter(pr -> !pr.isEmpty()).ifPresent(consent::setPaymentReference);
				ex.response().path("data", "recurringPaymentId").string().filter(id -> !id.isEmpty()).ifPresent(consent::addPaymentId);
			}));
	}

	// recurringConfiguration.automatic field extraction, shared by the response and request variants above

	private enum AutomaticField {
		AMOUNT_TYPE("amountType",
			automatic -> automatic.object().map(a -> a.has("fixedAmount") ? "FIXO" : "VARIAVEL")),
		HAS_MINIMUM_AMOUNT("hasMinimumAmount",
			automatic -> automatic.object().map(a -> a.has("minimumVariableAmount") ? "TRUE" : "FALSE")),
		INTERVAL("interval",
			automatic -> automatic.path("interval").string()),
		IS_FIRST_PAYMENT("isFirstPayment",
			automatic -> automatic.object().map(a -> a.has("firstPayment") ? "TRUE" : "FALSE")),
		REFERENCE_START_DATE("referenceStartDate",
			automatic -> automatic.path("referenceStartDate").string()),
		IS_RETRY_ACCEPTED("isRetryAccepted",
			automatic -> automatic.path("isRetryAccepted").bool().map(b -> b ? "TRUE" : "FALSE"));

		private final String field;
		private final Function<SafeJson, Optional<String>> mapper;

		AutomaticField(String field, Function<SafeJson, Optional<String>> mapper) {
			this.field = field;
			this.mapper = mapper;
		}
	}

	private void addAutomaticField(JsonObject info, PcmExchange ex, AutomaticField field, Precondition precondition, Supplier<SafeJson> automatic) {
		ex.guard().putOrEmpty(info, field.field, precondition, () -> field.mapper.apply(automatic.get()));
	}

	private SafeJson responseAutomaticConfig(PcmExchange ex) {
		return ex.response().path("data", "recurringConfiguration", "automatic");
	}

	private SafeJson requestAutomaticConfig(PcmExchange ex) {
		return ex.request().path("data", "recurringConfiguration", "automatic");
	}
}
