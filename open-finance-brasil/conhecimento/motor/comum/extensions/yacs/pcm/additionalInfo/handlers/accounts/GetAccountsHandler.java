package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.accounts;

import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetAccountsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public GetAccountsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/accounts/v2/accounts",
			"/open-banking/accounts/v2/accounts/{accountId}",
			"/open-banking/accounts/v2/accounts/{accountId}/balances",
			"/open-banking/accounts/v2/accounts/{accountId}/overdraft-limits",
			"/open-banking/accounts/v2/accounts/{accountId}/reserved-balances",
			"/open-banking/accounts/v2/accounts/{accountId}/transactions",
			"/open-banking/accounts/v2/accounts/{accountId}/transactions-current"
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
