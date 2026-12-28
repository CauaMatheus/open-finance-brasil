package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;
import java.util.Optional;

public class AddPaymentConsentRequestBodyToConfigDictCnpjKey extends AddPaymentConsentRequestBodyToConfig {

	private static final String DICT_CNPJ_PIX_KEY = "49YY2DVN000142";
	private static final String CREDITOR_PERSON_TYPE = "PESSOA_JURIDICA";
	private static final String CREDITOR_NAME = "João Silva";
	private static final String CREDITOR_ACCOUNT_ISPB = "99999008";
	private static final String CREDITOR_ACCOUNT_ISSUER = "0001";
	private static final String CREDITOR_ACCOUNT_NUMBER = "1122345";
	private static final String CREDITOR_ACCOUNT_TYPE = "CACC";

	@Override
	protected JsonObject buildConsentRequest(
		String loggedUserIdentification,
		String paymentAmount,
		Optional<Map<String, Object>> debtorAccount,
		Optional<String> businessEntityIdentification,
		Environment env) {

		JsonObject consentRequest = super.buildConsentRequest(
			loggedUserIdentification, paymentAmount, debtorAccount, businessEntityIdentification, env);

		JsonObject data = consentRequest.getAsJsonObject("data");

		JsonObject creditor = data.getAsJsonObject("creditor");
		creditor.addProperty("personType", CREDITOR_PERSON_TYPE);
		creditor.addProperty("cpfCnpj", DICT_CNPJ_PIX_KEY);
		creditor.addProperty("name", CREDITOR_NAME);

		JsonObject details = data.getAsJsonObject("payment").getAsJsonObject("details");
		details.addProperty("proxy", DICT_CNPJ_PIX_KEY);

		JsonObject creditorAccount = details.getAsJsonObject("creditorAccount");
		creditorAccount.addProperty("ispb", CREDITOR_ACCOUNT_ISPB);
		creditorAccount.addProperty("issuer", CREDITOR_ACCOUNT_ISSUER);
		creditorAccount.addProperty("number", CREDITOR_ACCOUNT_NUMBER);
		creditorAccount.addProperty("accountType", CREDITOR_ACCOUNT_TYPE);

		logSuccess("Set the creditor to the alphanumeric CNPJ Pix key registered in the Sandbox DICT", args("consentRequest", consentRequest));
		return consentRequest;
	}
}
