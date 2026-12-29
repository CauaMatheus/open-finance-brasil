package net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;

import java.util.List;
import java.util.Optional;

/**
 * additionalInfo fields for consents and recurring consents: consent ids (from URL, body or
 * tracked consents) and linked-journey metadata. Each {@code add*} method writes one field
 * through the exchange's guard.
 */
public final class ConsentFields {

	public void addRecurringConsentIdFromBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "recurringConsentId",
			() -> ex.response().path("data", "recurringConsentId").string());
	}

	public void addRecurringConsentIdFromListBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "recurringConsentId",
			() -> ex.response().path("data").first().path("recurringConsentId").string());
	}

	public void addConsentIdFromResponseBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrEmpty(info, "consentId", ex.statusNot4xx5xx(),
			() -> ex.response().path("data", "consentId").string());
	}

	public void addConsentIdFromResponseBodyOrTrackedOnError(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		if (ex.statusCode() >= 400 && ex.statusCode() < 600) {
			ex.guard().putOrEmpty(info, "consentId", () -> UriIds.lastPathSegment(ex.requestUri())
				.flatMap(paymentId -> TrackedConsent.byPaymentId(myConsents, paymentId))
				.map(TrackedConsent::getConsentId)
				.or(() -> lastTrackedConsentId(myConsents)));
		} else {
			ex.guard().putOrEmpty(info, "consentId", () -> ex.response().path("data", "consentId").string());
		}
	}

	public void trackPaymentIds(PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().isolate("trackedPaymentIds", () -> {
			List<SafeJson> items = ex.responseData().isArray() ? ex.responseData().elements() : List.of(ex.responseData());
			for (SafeJson item : items) {
				item.path("paymentId").string().ifPresent(paymentId ->
					item.path("consentId").string()
						.flatMap(id -> TrackedConsent.byId(myConsents, id))
						.ifPresent(consent -> consent.addPaymentId(paymentId)));
			}
		});
	}

	public void addConsentId(JsonObject info, PcmExchange ex, String url) {
		ex.guard().putOrEmpty(info, "consentId", () -> UriIds.urnSegment(url));
	}

	public void addRecurringConsentId(JsonObject info, PcmExchange ex, String url) {
		ex.guard().putOrEmpty(info, "recurringConsentId", () -> UriIds.urnSegment(url));
	}

	public void addRecurringConsentIdFromUrlOrTrackedPayments(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().putOrEmpty(info, "recurringConsentId", () -> UriIds.queryParam(ex.requestUri(), "recurringConsentId")
			.or(() -> UriIds.segmentAfterRecurringPayments(ex.requestUri())
				.flatMap(id -> TrackedConsent.byPaymentId(myConsents, id))
				.map(TrackedConsent::getConsentId)
				.filter(id -> !id.isEmpty()))
			.or(() -> lastTrackedConsentId(myConsents)));
	}

	public void addConsentIdFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		addTrackedConsentIdAs(info, ex, myConsents, "consentId");
	}

	private void addTrackedConsentIdAs(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents, String propertyName) {
		ex.guard().putOrEmpty(info, propertyName, () -> lastTrackedConsentId(myConsents));
	}

	public void addConsentIdFromResponseOrTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().putOrEmpty(info, "consentId", () -> ex.responseData().firstIfArray().path("consentId").string()
			.or(() -> lastTrackedConsentId(myConsents)));
	}

	public void addConsentIdFromUrlOrTrackedConsents(JsonObject info, PcmExchange ex, String url, List<TrackedConsent> myConsents) {
		ex.guard().putOrEmpty(info, "consentId", () -> UriIds.urnSegment(url)
			.or(() -> lastTrackedConsentId(myConsents)));
	}

	private Optional<String> lastTrackedConsentId(List<TrackedConsent> myConsents) {
		if (myConsents.isEmpty()) {
			return Optional.empty();
		}
		return Optional.ofNullable(myConsents.get(myConsents.size() - 1).getConsentId());
	}

	public void addRecurringConsentIdFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "recurringConsentId", () -> ex.request().path("data", "recurringConsentId").string());
	}

	public static String personTypeOf(JsonObject data) {
		return data.has("businessEntity") ? "PJ" : "PF";
	}

	/**
	 * Captures personType from the consent creation request onto the tracked consent — consent
	 * responses never carry businessEntity, so GET/DELETE handlers can only recover it from here.
	 */
	public void trackPersonType(PcmExchange ex, List<TrackedConsent> myConsents, String testId) {
		ex.guard().isolate("trackedPersonType", () -> ex.response().path("data", "consentId").string().ifPresent(consentId -> {
			String personType = ex.request().path("data").object()
				.map(ConsentFields::personTypeOf).orElse("PF");
			TrackedConsent consent = TrackedConsent.byId(myConsents, consentId)
				.orElseGet(() -> {
					TrackedConsent created = new TrackedConsent(testId);
					created.setConsentId(consentId);
					myConsents.add(created);
					return created;
				});
			consent.setPersonType(personType);
		}));
	}

	public void addPersonTypeFromTrackedConsents(JsonObject info, PcmExchange ex, List<TrackedConsent> myConsents) {
		ex.guard().putOrDefault(info, "personType", "PF", () -> SafeJson.of(info).path("consentId").string()
			.flatMap(consentId -> TrackedConsent.byId(myConsents, consentId))
			.map(TrackedConsent::getPersonType));
	}

	public void addConsentIdOrRecurringConsentIdFromRequestBody(JsonObject info, PcmExchange ex) {
		ex.guard().isolate("consentId/recurringConsentId", () -> ex.requestBody().ifPresent(body -> {
			SafeJson data = SafeJson.of(body).path("data");
			data.path("consentId").string().ifPresentOrElse(
				id -> info.addProperty("consentId", id),
				() -> data.path("recurringConsentId").string()
					.ifPresent(id -> info.addProperty("recurringConsentId", id)));
		}));
	}

	public void addJourneyIsLinkedFromPostRequest(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "journeyIsLinked", "FALSE", () -> ex.request().path("data", "isLinked").bool()
			.map(isLinked -> isLinked ? "TRUE" : "FALSE"));
	}

	public void addJourneyIsLinkedFromGetResponse(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "journeyIsLinked", "FALSE", () -> ex.response().path("data", "journey", "isLinked").bool()
			.map(isLinked -> isLinked ? "TRUE" : "FALSE"));
	}

	public void addJourneyIsLinkedFromPostRequestJourney(JsonObject info, PcmExchange ex) {
		ex.guard().putOrDefault(info, "journeyIsLinked", "FALSE", () -> ex.request().path("data", "journey", "isLinked").bool()
			.map(isLinked -> isLinked ? "TRUE" : "FALSE"));
	}

	/** APPLIES only when the report's journeyIsLinked was extracted as TRUE — linkId is meaningless otherwise. */
	private Precondition journeyIsLinked(JsonObject info) {
		return () -> "TRUE".equals(SafeJson.of(info).path("journeyIsLinked").string().orElse(null))
			? Precondition.Result.APPLIES : Precondition.Result.SKIP;
	}

	public void addJourneyLinkIdFromPostRequest(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "journeyLinkId", journeyIsLinked(info),
			() -> ex.request().path("data", "journey", "linkId").string());
	}

	public void addJourneyLinkIdFromGetResponse(JsonObject info, PcmExchange ex) {
		ex.guard().putOrOmit(info, "journeyLinkId", journeyIsLinked(info),
			() -> ex.response().path("data", "journey", "linkId").string());
	}
}
