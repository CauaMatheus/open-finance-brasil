package net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.ui.ServerInfoTemplate;
import org.springframework.http.HttpMethod;

import java.util.List;

public class PostRecurringConsentsHandler extends BaseHandler {

	private final Environment env;
	private final String pcmTokenIdPepper;

	public PostRecurringConsentsHandler(ServerInfoTemplate serverInfoTemplate, Environment env, String pcmTokenIdPepper) {
		super(serverInfoTemplate);
		this.env = env;
		this.pcmTokenIdPepper = pcmTokenIdPepper;
	}

	@Override
	public List<String> getDecoratedEndpoints() {
		return List.of(
			"/open-banking/automatic-payments/v2/recurring-consents"
		);
	}

	@Override
	public HttpMethod getMethod() {
		return HttpMethod.POST;
	}

	@Override
	public void handle(JsonObject additionalInfo, PcmExchange exchange) {
		addStatus(additionalInfo, exchange);
		consents.addRecurringConsentIdFromBody(additionalInfo, exchange);
		addPersonTypeFromBusinessEntity(additionalInfo, exchange);
		addCompanyProfileInfo(additionalInfo);
		addAuthorisationFlowIntent(additionalInfo, exchange, env);
		payments.addPaymentTypeFromRequestBody(additionalInfo, exchange);
		automaticPayments.addAmountTypeFromRequestBody(additionalInfo, exchange);
		automaticPayments.addHasMinimumAmountFromRequestBody(additionalInfo, exchange);
		automaticPayments.addIntervalFromRequestBody(additionalInfo, exchange);
		automaticPayments.addIsFirstPaymentFromRequestBody(additionalInfo, exchange);
		automaticPayments.addIsRetryAcceptedFromRequestBody(additionalInfo, exchange);
		automaticPayments.addReferenceStartDateFromRequestBody(additionalInfo, exchange);
		automaticPayments.addRejectionReason(additionalInfo, exchange);
		automaticPayments.addRevocationReason(additionalInfo, exchange);
		addTokenId(additionalInfo, exchange, pcmTokenIdPepper);
		consents.addJourneyIsLinkedFromPostRequestJourney(additionalInfo, exchange);
		consents.addJourneyLinkIdFromPostRequest(additionalInfo, exchange);
		addErrorCodes(additionalInfo, exchange);
	}
}
