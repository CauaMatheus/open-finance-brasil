package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PatchPixPaymentHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public PatchPixPaymentHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/payments/v4/pix/payments/{paymentId}",
			"/open-banking/payments/v5/pix/payments/{paymentId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addAuthorisationFlow(additionalInfo, exchange);
		consents.addConsentIdFromResponseBodyOrTrackedOnError(additionalInfo, exchange, myConsents);
		payments.addLocalInstrument(additionalInfo, exchange);
		payments.addPaymentTypeFromTrackedConsents(additionalInfo, exchange, myConsents);
		payments.addCancellationReasonFromResponseBody(additionalInfo,exchange);
		if (!additionalInfo.has("paymentType")) {
			payments.addPaymentTypeFromE2EID(additionalInfo, exchange);
		}
		payments.addPaymentStatus(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
	}
}
