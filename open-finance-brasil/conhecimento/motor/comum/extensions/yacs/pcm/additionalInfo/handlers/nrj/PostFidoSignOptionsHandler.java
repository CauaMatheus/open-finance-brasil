package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;


public class PostFidoSignOptionsHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public PostFidoSignOptionsHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}
	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/enrollments/v2/enrollments/{enrollmentId}/fido-sign-options"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		String url = exchange.requestUri();

		enrollments.addEnrollmentIdFromUri(additionalInfo, exchange, url);
		addClientIp(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
		enrollments.addPlatform(additionalInfo, exchange);
		enrollments.addRp(additionalInfo, exchange);
		consents.addConsentIdOrRecurringConsentIdFromRequestBody(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
	}
}
