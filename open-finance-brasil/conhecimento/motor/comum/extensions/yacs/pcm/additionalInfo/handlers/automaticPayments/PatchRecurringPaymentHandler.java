package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PatchRecurringPaymentHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PatchRecurringPaymentHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/open-banking/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId}");
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addRecurringConsentIdFromBody(additionalInfo, exchange);
		if (!additionalInfo.has("recurringConsentId")) {
			consents.addRecurringConsentIdFromUrlOrTrackedPayments(additionalInfo, exchange, myConsents);
		}
		automaticPayments.addRecurringPaymentId(additionalInfo, exchange);
		payments.addLocalInstrument(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		payments.addCancellationReasonFromResponseBody(additionalInfo, exchange);
		automaticPayments.addRejectionReasonFromRecurringPayment(additionalInfo, exchange);
		addAuthorisationFlow(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		automaticPayments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents, exchange.statusNot4xx5xx());
		payments.addPaymentReference(additionalInfo, exchange,
			automaticPayments.trackedPaymentTypeIs(additionalInfo, myConsents, "AUTOMATIC"), myConsents);
	}
}
