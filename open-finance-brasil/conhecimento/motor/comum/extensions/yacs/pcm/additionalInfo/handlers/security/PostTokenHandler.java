package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.security;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostTokenHandler extends BaseHandler {

	private final String pcmTokenIdPepper;
	private final Environment env;

	public PostTokenHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper, Environment env) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
		this.env = env;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of("/token");
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		addGrantType(additionalInfo, exchange, env);
		addTokenIdFromResponse(additionalInfo, exchange, "access_token", pcmTokenIdPepper);
		addConsentIdIfApplicable(additionalInfo, exchange, env);
		addEnrollmentIdIfApplicable(additionalInfo, exchange, env);
	}
}
