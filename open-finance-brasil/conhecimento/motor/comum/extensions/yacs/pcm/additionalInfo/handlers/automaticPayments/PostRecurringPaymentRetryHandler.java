package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostRecurringPaymentRetryHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PostRecurringPaymentRetryHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/open-banking/automatic-payments/v2/pix/recurring-payments/{originalRecurringPaymentId}/retry");
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addRecurringConsentIdFromBody(additionalInfo, exchange);
		if (!additionalInfo.has("recurringConsentId")) {
			consents.addRecurringConsentIdFromRequestBody(additionalInfo, exchange);
		}
		if (!additionalInfo.has("recurringConsentId")) {
			consents.addRecurringConsentIdFromUrlOrTrackedPayments(additionalInfo, exchange, myConsents);
		}
		automaticPayments.addRecurringPaymentId(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		String url = exchange.requestUri();
		automaticPayments.addOriginalRecurringPaymentIdFromUri(additionalInfo, exchange, url);
		payments.addPaymentReferenceForPostOrPatch(additionalInfo, exchange);
		automaticPayments.trackPaymentFields(additionalInfo, exchange, myConsents);
		payments.addAutoLocalInstrument(additionalInfo);
		addErrorCodes(additionalInfo, exchange);
		payments.addCancellationReasonFromResponseBody(additionalInfo, exchange);
		automaticPayments.addRejectionReasonFromRecurringPayment(additionalInfo, exchange);
		addAuthorisationFlow(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		automaticPayments.addPaymentTypeFromTrackedConsentsByRequest(additionalInfo, exchange, myConsents);
	}
}
