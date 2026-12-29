package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;


public class GetEnrollmentHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public GetEnrollmentHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		enrollments.addEnrollmentId(additionalInfo, exchange);
		addStatus(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
		addPersonType(additionalInfo, exchange);
		enrollments.addCancellationFromEnrollmentResponseBody(additionalInfo, exchange);
		enrollments.addRejectionReasonCodeFromEnrollment(additionalInfo, exchange);
		addClientIp(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addJourneyIsLinkedFromGetResponse(additionalInfo, exchange);
		consents.addJourneyLinkIdFromGetResponse(additionalInfo, exchange);
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/enrollments/v2/enrollments/{enrollmentId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.GET;
	}
}
