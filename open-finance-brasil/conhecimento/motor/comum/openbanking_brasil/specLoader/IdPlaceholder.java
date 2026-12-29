package net.openid.conformance.openbanking_brasil.specLoader;

import java.util.Map;

public enum IdPlaceholder {
	CONSENT_ID("consentId"),
	PAYMENT_ID("paymentId"),
	ENROLLMENT_ID("enrollmentId"),
	RECURRING_CONSENT_ID("recurringConsentId");

	private static final Map<String, IdPlaceholder> BY_FIELD_NAME = Map.of(
		CONSENT_ID.fieldName, CONSENT_ID,
		PAYMENT_ID.fieldName, PAYMENT_ID,
		ENROLLMENT_ID.fieldName, ENROLLMENT_ID,
		RECURRING_CONSENT_ID.fieldName, RECURRING_CONSENT_ID
	);

	private final String fieldName;

	IdPlaceholder(String fieldName) {
		this.fieldName = fieldName;
	}

	public String fieldName() {
		return fieldName;
	}

	public static IdPlaceholder forFieldName(String fieldName) {
		return BY_FIELD_NAME.get(fieldName);
	}
}
