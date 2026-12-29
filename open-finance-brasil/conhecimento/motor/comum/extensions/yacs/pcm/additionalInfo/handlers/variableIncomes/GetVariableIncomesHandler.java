package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.variableIncomes;

import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetVariableIncomesHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public GetVariableIncomesHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/variable-incomes/v1/investments",
			"/open-banking/variable-incomes/v1/investments/{investmentId}",
			"/open-banking/variable-incomes/v1/investments/{investmentId}/balances",
			"/open-banking/variable-incomes/v1/investments/{investmentId}/transactions",
			"/open-banking/variable-incomes/v1/investments/{investmentId}/transactions-current",
			"/open-banking/variable-incomes/v1/broker-notes/{brokerNoteId}"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.GET;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		consents.addConsentIdFromTrackedConsents(additionalInfo, exchange, myConsents);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
	}
}
