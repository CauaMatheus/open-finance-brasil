package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.paymentConsents;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetPaymentConsentHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public GetPaymentConsentHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/payments/v4/consents/{consentId}",
			"/open-banking/payments/v5/consents/{consentId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.GET;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();

		consents.addConsentId(additionalInfo, exchange, url);
		payments.addPaymentStatus(additionalInfo, exchange);
		payments.addPaymentRejectionReasonCode(additionalInfo, exchange);
		payments.addPaymentRejectionReasonDetail(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addErrorCodes(additionalInfo, exchange);
	}
}
