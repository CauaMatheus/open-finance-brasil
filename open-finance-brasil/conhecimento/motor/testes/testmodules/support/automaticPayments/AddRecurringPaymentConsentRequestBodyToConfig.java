package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;

public class AddRecurringPaymentConsentRequestBodyToConfig extends AbstractCondition {

	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");
	private static final int EXPIRATION_TIME_DAYS = 180;

	@Override
	@PreEnvironment(required = "config")

	public Environment evaluate(Environment env) {
		JsonElement brasilPaymentConsent = env.getElementFromObject("config", "resource.brazilAutomaticPaymentConsentFvp");
		if (brasilPaymentConsent == null) {

			String loggedUserIdentification = Optional.ofNullable(env.getString("config", "resource.loggedUserIdentification"))
				.orElse(DictHomologKeys.PROXY_EMAIL_CPF);

			var debtorAccountIspb = Optional.ofNullable(env.getString("config", "resource.debtorAccountIspb"));
			var debtorAccountIssuer = Optional.ofNullable(env.getString("config", "resource.debtorAccountIssuer"));
			var debtorAccountNumber = Optional.ofNullable(env.getString("config", "resource.debtorAccountNumber"));
			var debtorAccountType = Optional.ofNullable(env.getString("config", "resource.debtorAccountType"));

			var recurringConfiguration = Optional.ofNullable(env.getObject("recurring_configuration_object"));
			var businessEntityIdentification = Optional.ofNullable(env.getString("config", "resource.businessEntityIdentification"));

			String creditorName = extractFromConfigOrDie(env, "resource.creditorName");

			String creditorIdentification;
			String creditorPersonType;
			if (enableBusinessIdentification()) {
				creditorIdentification = businessEntityIdentification.orElse(loggedUserIdentification);
				creditorPersonType = businessEntityIdentification.isPresent() ? "PESSOA_JURIDICA" : "PESSOA_NATURAL";
			}
			else {
				creditorIdentification = loggedUserIdentification;
				creditorPersonType = "PESSOA_NATURAL";
			}
			JsonArray creditors = new JsonArray();
			creditors.add(
				new JsonObjectBuilder()
					.addField("personType", creditorPersonType)
					.addField("cpfCnpj", creditorIdentification)
					.addField("name", creditorName)
					.build()
			);

			JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder()
				.addFields("data.loggedUser.document", Map.of(
					"identification", loggedUserIdentification,
					"rel", "CPF")
				)
				.addFields("data", Map.of(
					"creditors", creditors
				));

			debtorAccountIspb.ifPresent(ispb -> jsonObjectBuilder.addField("data.debtorAccount.ispb", ispb));
			debtorAccountIssuer.ifPresent(issuer -> jsonObjectBuilder.addField("data.debtorAccount.issuer", issuer));
			debtorAccountNumber.ifPresent(number -> jsonObjectBuilder.addField("data.debtorAccount.number", number));
			debtorAccountType.ifPresent(type -> jsonObjectBuilder.addField("data.debtorAccount.accountType", type));

			recurringConfiguration.ifPresent(recConfigObj -> jsonObjectBuilder
				.addField("data.recurringConfiguration", recConfigObj));

			if (enableBusinessIdentification()) {
				businessEntityIdentification.ifPresent(identification -> jsonObjectBuilder
					.addFields("data.businessEntity.document", Map.of(
						"identification", identification,
						"rel", "CNPJ"
					)));
			}

			JsonObject consentRequest = jsonObjectBuilder.build();
			env.putObject("config", "resource.brazilPaymentConsent", consentRequest);
			logSuccess("Consent request body was added to the config", args("consentRequest", consentRequest));
		}else
		{
			var recurringConfiguration = Optional.ofNullable(env.getObject("recurring_configuration_object"));
			recurringConfiguration.ifPresent(recConfigObj -> {
				JsonObject data = brasilPaymentConsent.getAsJsonObject().getAsJsonObject("data");
				data.remove("payment");
				data.add("recurringConfiguration", recConfigObj);
			});
			env.putObject("config", "resource.brazilPaymentConsent", brasilPaymentConsent.getAsJsonObject());
			logSuccess("Consent request body was added to the config", args("consentRequest", brasilPaymentConsent));
		}

		env.putString("config", "resource.brazilPaymentConsent.data.expirationDateTime", addExpirationDateTime(env));

		return env;
	}

	private String addExpirationDateTime(Environment env) {
		LocalDateTime now = ZonedDateTime.now(ZoneOffset.UTC).toLocalDateTime();
		LocalDateTime expirationDateTime = now.plusDays(EXPIRATION_TIME_DAYS);

		if (env.getObject("recurring_configuration_object") != null && env.getObject("recurring_configuration_object").has("automatic")) {
			expirationDateTime = expirationDateTime.withHour(23).withMinute(59).withSecond(59);
		}

		return expirationDateTime.format(DATE_TIME_FORMATTER);
	}

	private String extractFromConfigOrDie(Environment env, final String path) {
		Optional<String> string = Optional.ofNullable(env.getString("config", path));
		return string.orElseThrow(() -> error(String.format("Unable to find element %s in config", path)));
	}

	protected boolean enableBusinessIdentification() {
		return true;
	}
}
