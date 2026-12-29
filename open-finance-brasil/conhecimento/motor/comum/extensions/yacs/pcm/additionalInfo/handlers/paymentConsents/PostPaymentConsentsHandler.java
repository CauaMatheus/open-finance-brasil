package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.paymentConsents;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostPaymentConsentsHandler extends BaseHandler {

	private final String pcmTokenIdPepper;
	private final Environment env;

	public PostPaymentConsentsHandler(ServerInfoTemplate serverInfoTemplate, String pcmTokenIdPepper, Environment env) {
		super(serverInfoTemplate);
		this.pcmTokenIdPepper = pcmTokenIdPepper;
		this.env = env;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/payments/v4/consents",
			"/open-banking/payments/v5/consents"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addConsentIdFromResponseBody(additionalInfo, exchange);
		addAuthorisationFlowIntent(additionalInfo, exchange, env);
		payments.addLocalInstrumentFromRequestObject(additionalInfo, exchange, env.getObject("consent_endpoint_request"));
		if (!additionalInfo.has("localInstrument")) {
			payments.addLocalInstrumentForPost(additionalInfo, exchange);
		}
		addPersonTypeFromRequestBody(additionalInfo, exchange);
		addCompanyProfileInfo(additionalInfo);
		payments.addPaymentDateFromResponseBody(additionalInfo, exchange);
		payments.addPaymentScheduleFromResponseBody(additionalInfo, exchange);
		payments.addPaymentTypeFromRequestBody(additionalInfo, exchange);
		payments.addPaymentStatus(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		addErrorCodes(additionalInfo, exchange);
	}
}
