package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostEnrollmentsHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public PostEnrollmentsHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/enrollments/v2/enrollments"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		enrollments.addEnrollmentId(additionalInfo, exchange);
		addPersonType(additionalInfo, exchange);
		addCompanyProfileInfo(additionalInfo);
		addErrorCodes(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addJourneyIsLinkedFromPostRequestJourney(additionalInfo, exchange);
		consents.addJourneyLinkIdFromPostRequest(additionalInfo, exchange);
	}
}
