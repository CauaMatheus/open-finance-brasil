package net.openid.conformance.extensions.yacs.pcm;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TrackedConsent {

	private final String testId;
	private String consentId;
	private String accessToken;
	private String authCode;
	private String paymentType;	// For automatic payments additional info purposes;
	private String personType;	// Captured from the consent creation request; consent GET/DELETE responses never carry businessEntity
	private String localInstrument;
	private String paymentReference;
	private final List<String> paymentIds = new ArrayList<>();


	public TrackedConsent(String testId) {
		this.testId = testId;
	}

	public static Optional<TrackedConsent> byId(List<TrackedConsent> consents, String consentId) {
		return consents.stream()
			.filter(c -> consentId.equals(c.getConsentId()))
			.findFirst();
	}

	public static Optional<TrackedConsent> byPaymentId(List<TrackedConsent> consents, String paymentId) {
		return consents.stream().filter(c -> c.getPaymentIds().contains(paymentId)).findFirst();
	}

	public String getConsentId() {
		return consentId;
	}

	public void setConsentId(String consentId) {
		this.consentId = consentId;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getTestId() {
		return testId;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getAuthCode() {
		return authCode;
	}

	public String getPaymentType() { return paymentType; }

	public void setPaymentType(String paymentType) { this.paymentType = paymentType;}

	public String getPersonType() { return personType; }

	public void setPersonType(String personType) { this.personType = personType; }

	public String getLocalInstrument() { return localInstrument; }

	public void setLocalInstrument(String localInstrument) { this.localInstrument = localInstrument; }

	public String getPaymentReference() { return paymentReference; }

	public void setPaymentReference(String paymentReference) { this.paymentReference = paymentReference; }

	public List<String> getPaymentIds() { return paymentIds; }

	public void addPaymentId(String paymentId) { paymentIds.add(paymentId); }
}
