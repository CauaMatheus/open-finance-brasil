package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.ui.ServerInfoTemplate;

import java.util.List;

public class GetRecurringPaymentsHandler extends GetRecurringPaymentHandler {

	public GetRecurringPaymentsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate, myConsents, pcmTokenIdPepper);
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/automatic-payments/v2/pix/recurring-payments"
		);
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addRecurringConsentIdFromListBody(additionalInfo, exchange);
		if (!additionalInfo.has("recurringConsentId")) {
			consents.addRecurringConsentIdFromUrlOrTrackedPayments(additionalInfo, exchange, myConsents);
		}
		automaticPayments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents, exchange.statusNot4xx5xx());
		addAuthorisationFlowTokenIdAndErrorCodes(additionalInfo, exchange);
		payments.addPaymentListFromResponseBody(additionalInfo, exchange, true);
		payments.mirrorFirstPaymentListItemToTopLevel(additionalInfo);
		if (!additionalInfo.has("localInstrument")) {
			automaticPayments.addLocalInstrumentFromTrackedConsents(additionalInfo, exchange, myConsents);
		}
	}
}
