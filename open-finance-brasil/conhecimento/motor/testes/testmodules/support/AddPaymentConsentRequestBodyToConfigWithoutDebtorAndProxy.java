package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import java.util.Optional;

public class AddPaymentConsentRequestBodyToConfigWithoutDebtorAndProxy extends AddPaymentConsentRequestBodyToConfig {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String loggedUserIdentification = extractFromConfigOrDie(env, "resource.loggedUserIdentification");
		String creditorAccountIspb = extractFromConfigOrDie(env, "resource.creditorAccountIspb");
		String creditorAccountIssuer = extractFromConfigOrDie(env, "resource.creditorAccountIssuer");
		String creditorAccountNumber = extractFromConfigOrDie(env, "resource.creditorAccountNumber");
		String creditorAccountType = extractFromConfigOrDie(env, "resource.creditorAccountAccountType");
		String creditorName = extractFromConfigOrDie(env, "resource.creditorName");
		String creditorCpfCnpj = extractFromConfigOrDie(env, "resource.creditorCpfCnpj");
		Optional<String> businessEntityIdentification =
			Optional.ofNullable(env.getString("config", "resource.businessEntityIdentification"));

		String personType = switch (creditorCpfCnpj.length()) {
			case 11 -> "PESSOA_NATURAL";
			case 14 -> "PESSOA_JURIDICA";
			default -> throw error("creditorCpfCnpj should be either a CPF (11 digits) or a CNPJ (14 digits)",
				args("creditorCpfCnpj", creditorCpfCnpj));
		};

		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));

		JsonObjectBuilder builder = new JsonObjectBuilder()
			.addFields("data.loggedUser.document", Map.of(
				"identification", loggedUserIdentification,
				"rel", "CPF"))
			.addFields("data.creditor", Map.of(
				"personType", personType,
				"cpfCnpj", creditorCpfCnpj,
				"name", creditorName))
			.addFields("data.payment", Map.of(
				"type", "PIX",
				"currency", "BRL",
				"amount", "",
				"date", currentDate.toString()))
			.addField("data.payment.details.localInstrument", "MANU")
			.addFields("data.payment.details.creditorAccount", Map.of(
				"ispb", creditorAccountIspb,
				"issuer", creditorAccountIssuer,
				"number", creditorAccountNumber,
				"accountType", creditorAccountType));

		businessEntityIdentification.ifPresent(id ->
			builder.addFields("data.businessEntity.document", Map.of(
				"identification", id,
				"rel", "CNPJ"))
		);

		JsonObject consentRequest = builder.build();
		env.putObject("config", "resource.brazilPaymentConsent", consentRequest);
		logSuccess("Consent request body was added to the config (without debtor and proxy)", args("consentRequest", consentRequest));
		return env;
	}
}
