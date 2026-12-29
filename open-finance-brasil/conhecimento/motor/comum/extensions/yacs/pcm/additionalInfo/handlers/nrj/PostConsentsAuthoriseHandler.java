package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostConsentsAuthoriseHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public PostConsentsAuthoriseHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/enrollments/v2/consents/{consentId}/authorise"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();

		enrollments.addEnrollmentIdFromRequestBody(additionalInfo, exchange);
		addPersonType(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
		addClientIp(additionalInfo, exchange);
		consents.addConsentId(additionalInfo, exchange, url);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addNfcPayment(additionalInfo, exchange);
	}
}
