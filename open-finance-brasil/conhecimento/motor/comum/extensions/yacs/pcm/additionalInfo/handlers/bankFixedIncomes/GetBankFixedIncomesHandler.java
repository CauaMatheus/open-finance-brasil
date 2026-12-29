package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.bankFixedIncomes;

import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetBankFixedIncomesHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public GetBankFixedIncomesHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/bank-fixed-incomes/v1/investments",
			"/open-banking/bank-fixed-incomes/v1/investments/{investmentId}",
			"/open-banking/bank-fixed-incomes/v1/investments/{investmentId}/balances",
			"/open-banking/bank-fixed-incomes/v1/investments/{investmentId}/transactions",
			"/open-banking/bank-fixed-incomes/v1/investments/{investmentId}/transactions-current"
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
