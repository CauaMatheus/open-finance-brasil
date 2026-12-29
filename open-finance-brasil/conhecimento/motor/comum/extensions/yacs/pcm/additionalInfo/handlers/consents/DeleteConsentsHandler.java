package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class DeleteConsentsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public DeleteConsentsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/consents/v2/consents/{consentId}",
			"/open-banking/consents/v3/consents/{consentId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.DELETE;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();
		consents.addConsentIdFromUrlOrTrackedConsents(additionalInfo, exchange, url, myConsents);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addPersonTypeFromTrackedConsents(additionalInfo, exchange, myConsents);
	}
}
