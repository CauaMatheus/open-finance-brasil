package net.openid.conformance.openbanking_brasil.testmodules.support.yacs;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import java.util.Random;

public class InsertBrazilAutomaticPixPaymentRecurringConsentProdValues extends AbstractCondition {

    @Override
    public Environment evaluate(Environment env) {

		String businessEntityIdentification = env.getString("config", "resource.brazilCnpj");

		JsonArray creditors = new JsonArray();
		creditors.add(new JsonObjectBuilder()
			.addField("personType", "PESSOA_JURIDICA")
			.addField("cpfCnpj", DictHomologKeys.PROXY_CNPJ_INITIATOR)
			.addField("name", DictHomologKeys.PROXY_PRODUCTION_NAME).build());

		JsonObjectBuilder consentRequestBuilder = new JsonObjectBuilder()
			.addFields(
				"data.loggedUser.document",
				Map.of("identification", DictHomologKeys.PROXY_PRODUCTION_CPF,
					"rel", "CPF")
			).addField("data.creditors", creditors)
			.addField("data.recurringConfiguration", this.buildRecurringConfiguration());

		if (businessEntityIdentification != null) {
			consentRequestBuilder.addFields(
				"data.businessEntity.document",
				Map.of("identification", businessEntityIdentification,
						"rel", "CNPJ")
			);
		}

        JsonObject consentRequest = consentRequestBuilder.build();
        env.putObject("config", "resource.brazilPaymentConsent", consentRequest);
        logSuccess("Consent request body was added to the config", args("consentRequest", consentRequest));

        return env;
    }

	protected JsonObject buildRecurringConfiguration() {

		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		Random random = new Random();
		float leftLimit = 0.01F;
		float rightLimit = 1F;
		double generatedFloat = leftLimit + random.nextFloat() * (rightLimit - leftLimit);

		JsonObject contractDebtor = new JsonObjectBuilder()
			.addField("identification", DictHomologKeys.PROXY_CNPJ_INITIATOR)
			.addField("rel", "CNPJ")
			.build();

		JsonObject creditorAccount = new JsonObjectBuilder()
			.addField("ispb", DictHomologKeys.PROXY_PRODUCTION_ISPB)
			.addField("issuer", DictHomologKeys.PROXY_PRODUCTION_BRANCH_NUMBER)
			.addField("number", DictHomologKeys.PROXY_PRODUCTION_ACCOUNT_NUMBER)
			.addField("accountType", DictHomologKeys.PROXY_PRODUCTION_ACCOUNT_TYPE)
			.build();

		JsonObject firstPayment = new JsonObjectBuilder()
			.addField("type", "PIX")
			.addField("date", currentDate.toString())
			.addField("currency", DictHomologKeys.PROXY_EMAIL_STANDARD_CURRENCY)
			.addField("amount", String.format("%.2f", generatedFloat))
			.addField("creditorAccount", creditorAccount)
			.build();

		return new JsonObjectBuilder()
			.addFields("automatic", Map.of(
				"contractId", "XE00038166201907261559y6j6",
				"interval", "SEMANAL",
				"isRetryAccepted", false,
				"firstPayment", firstPayment,
				"referenceStartDate", currentDate.toString()
			))
			.addFields("automatic.contractDebtor", Map.of(
				"name", DictHomologKeys.PROXY_PRODUCTION_NAME,
				"document", contractDebtor
			))
			.build();
	}
}
