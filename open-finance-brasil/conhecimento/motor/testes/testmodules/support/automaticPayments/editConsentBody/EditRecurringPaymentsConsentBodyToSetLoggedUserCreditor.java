package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AbstractEditObjectBodyToManipulateCnpjOrCpf;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class EditRecurringPaymentsConsentBodyToSetLoggedUserCreditor extends AbstractEditObjectBodyToManipulateCnpjOrCpf {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String loggedUserIdentification = env.getString("config", "resource.loggedUserIdentification");
		var businessEntityIdentification = Optional.ofNullable(env.getString("config", "resource.businessEntityIdentification"));

		JsonObject creditor = Optional.ofNullable(env.getElementFromObject("config", "resource.brazilPaymentConsent"))
			.map(consentElement -> consentElement.getAsJsonObject().getAsJsonObject("data"))
			.map(data -> data.getAsJsonArray("creditors"))
			.map(creditors -> creditors.get(0).getAsJsonObject())
			.orElseThrow(() -> error("Unable to find a creditor inside data.creditors in consents payload"));

		String identification = businessEntityIdentification.orElse(loggedUserIdentification);
		String personType = businessEntityIdentification.isPresent() ? "PESSOA_JURIDICA" : "PESSOA_NATURAL";

		creditor.addProperty("personType", personType);
		creditor.addProperty("cpfCnpj", identification);
		logSuccess("Updated creditor to match logged user or business entity", args(
			"updated identification", identification,
			"personType", personType,
			"creditor", creditor
		));

		return env;
	}
}
