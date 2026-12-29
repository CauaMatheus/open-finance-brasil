package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostConsentsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String testId;
	private final String pcmTokenIdPepper;

	public PostConsentsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String testId, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.testId = testId;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/consents/v2/consents",
			"/open-banking/consents/v3/consents"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addConsentIdFromResponseBody(additionalInfo, exchange);
		addPersonTypeFromRequestBody(additionalInfo, exchange);
		addCompanyProfileInfo(additionalInfo);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addJourneyIsLinkedFromPostRequest(additionalInfo, exchange);
		consents.trackPersonType(exchange, myConsents, testId);
	}
}
