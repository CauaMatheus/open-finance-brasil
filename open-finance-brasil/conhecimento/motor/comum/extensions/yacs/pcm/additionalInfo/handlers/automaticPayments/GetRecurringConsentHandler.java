package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetRecurringConsentHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public GetRecurringConsentHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}");
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.GET;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();
		consents.addRecurringConsentId(additionalInfo, exchange, url);
		automaticPayments.addPaymentType(additionalInfo, exchange);
		automaticPayments.addAmountType(additionalInfo, exchange);
		automaticPayments.addHasMinimumAmount(additionalInfo, exchange);
		automaticPayments.addInterval(additionalInfo, exchange);
		automaticPayments.addIsFirstPayment(additionalInfo, exchange);
		automaticPayments.addReferenceStartDate(additionalInfo, exchange);
		automaticPayments.addIsRetryAccepted(additionalInfo, exchange);
		addPersonType(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		automaticPayments.addRejectionReason(additionalInfo, exchange);
		automaticPayments.addRevocationReason(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addJourneyIsLinkedFromGetResponse(additionalInfo, exchange);
		consents.addJourneyLinkIdFromGetResponse(additionalInfo, exchange);
	}
}
