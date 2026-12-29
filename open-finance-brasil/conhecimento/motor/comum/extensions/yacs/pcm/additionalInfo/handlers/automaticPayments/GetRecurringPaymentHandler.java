package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.Precondition;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetRecurringPaymentHandler extends BaseHandler {

	protected final List<TrackedConsent> myConsents;
	protected final String pcmTokenIdPepper;

	public GetRecurringPaymentHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.GET;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addRecurringConsentIdFromBody(additionalInfo, exchange);
		if (!additionalInfo.has("recurringConsentId")) {
			consents.addRecurringConsentIdFromUrlOrTrackedPayments(additionalInfo, exchange, myConsents);
		}
		automaticPayments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents, exchange.statusNot4xx5xx());
		automaticPayments.addRecurringPaymentId(additionalInfo, exchange);
		payments.addLocalInstrument(additionalInfo, exchange);
		automaticPayments.addOriginalRecurringPaymentId(additionalInfo, exchange);
		// paymentReference is mandatory for automatic Pix only; an undecidable paymentType must still yield "" + issue, not a silent omission
		payments.addPaymentReference(additionalInfo, exchange,
			Precondition.allOf(exchange.statusNot4xx5xx(),
				automaticPayments.extractedPaymentTypeIs(additionalInfo, "AUTOMATIC")));
		addStatus(additionalInfo, exchange);
		payments.addCancellationReasonFromResponseBody(additionalInfo, exchange);
		automaticPayments.addRejectionReasonFromRecurringPayment(additionalInfo, exchange);
		addAuthorisationFlowTokenIdAndErrorCodes(additionalInfo, exchange);
	}

	protected void addAuthorisationFlowTokenIdAndErrorCodes(JsonObject additionalInfo, PcmExchange exchange) {
		addAuthorisationFlow(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addErrorCodes(additionalInfo, exchange);
	}
}
