package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostPixPaymentsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PostPixPaymentsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/payments/v4/pix/payments",
			"/open-banking/payments/v5/pix/payments"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		addAuthorisationFlow(additionalInfo, exchange);
		consents.addConsentIdFromResponseOrTrackedConsents(additionalInfo, exchange, myConsents);
		consents.trackPaymentIds(exchange, myConsents);
		payments.addLocalInstrumentForPost(additionalInfo, exchange);
		payments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents);
		if (!additionalInfo.has("paymentType")) {
			payments.addPaymentTypeFromE2EID(additionalInfo, exchange);
		}
		payments.addPaymentStatus(additionalInfo, exchange);
		payments.addPaymentListFromResponseBody(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addErrorCodes(additionalInfo, exchange);
	}
}
