package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;


public class PatchEnrollmentHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public PatchEnrollmentHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/enrollments/v2/enrollments/{enrollmentId}"
		);
	}


	@Override
	public HttpMethod getMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();

		enrollments.addEnrollmentIdFromUri(additionalInfo, exchange, url);
		addErrorCodes(additionalInfo, exchange);
		addPersonType(additionalInfo, exchange);
		enrollments.addCancellationFromEnrollmentRequestBody(additionalInfo, exchange);
		addClientIp(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
	}
}
