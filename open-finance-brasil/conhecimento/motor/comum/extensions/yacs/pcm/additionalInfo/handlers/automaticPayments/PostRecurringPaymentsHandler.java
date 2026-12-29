package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostRecurringPaymentsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PostRecurringPaymentsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/open-banking/automatic-payments/v2/pix/recurring-payments");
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
		automaticPayments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents);

		automaticPayments.addRecurringPaymentId(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		payments.addLocalInstrumentForPost(additionalInfo, exchange);
		payments.addPaymentReferenceForPostOrPatch(additionalInfo, exchange,
			automaticPayments.extractedPaymentTypeIs(additionalInfo, "AUTOMATIC"));
		automaticPayments.trackPaymentFields(additionalInfo, exchange, myConsents);
		addErrorCodes(additionalInfo, exchange);
		payments.addCancellationReasonFromResponseBody(additionalInfo, exchange);
		automaticPayments.addRejectionReasonFromRecurringPayment(additionalInfo, exchange);
		addAuthorisationFlow(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		automaticPayments.addRecurringPaymentDate(additionalInfo, exchange);
	}
}
