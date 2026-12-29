package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PatchPixPaymentsByConsentHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PatchPixPaymentsByConsentHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/payments/v4/pix/payments/consents/{consentId}",
			"/open-banking/payments/v5/pix/payments/consents/{consentId}",
			"/open-banking/payments/v5/consents/{consentId}/pix/payments"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();

		consents.addConsentId(additionalInfo, exchange, url);
		payments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addAuthorisationFlow(additionalInfo, exchange);
		payments.addPaymentStatusOrCancelled(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
	}
}
