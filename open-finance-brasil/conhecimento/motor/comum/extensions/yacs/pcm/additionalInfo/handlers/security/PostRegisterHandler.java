package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.security;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostRegisterHandler extends BaseHandler {

	private final String pcmTokenIdPepper;

	public PostRegisterHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/register");
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		addWebhookEnable(additionalInfo, exchange);
		addTokenIdFromResponse(additionalInfo, exchange, "registration_access_token", pcmTokenIdPepper);
	}
}
