package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.creditCardsAccounts;

import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.TrackedConsent;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetCreditCardAccountsHandler extends BaseHandler {

	private final List<TrackedConsent> myConsents;
	private final String pcmTokenIdPepper;

	public GetCreditCardAccountsHandler(ServerInfoTemplate serverInfoTemplate, List<TrackedConsent> myConsents, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.myConsents = myConsents;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}
	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/credit-cards-accounts/v2/accounts",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/limits",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions-current",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills",
			"/open-banking/credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills/{billId}/transactions"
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
