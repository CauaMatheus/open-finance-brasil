package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JsonObjectBuilder;

import java.util.Optional;

/**
 * Sweeping variant of {@link EditRecurringPaymentsConsentBodyToAddDefinedCreditor}: sets the consent creditor from the
 * sweeping-dedicated fields ({@code resource.creditorAccountSweepingName} and {@code resource.creditorSweepingCpfCnpj}),
 * so the recipient is the same-ownership entity required by the Transferências Inteligentes business rule.
 */
public class EditRecurringPaymentsConsentBodyToAddSweepingCreditor extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject resource = env.getObject("resource");

		JsonObject data = Optional.ofNullable(resource.getAsJsonObject("brazilPaymentConsent"))
			.map(consent -> consent.getAsJsonObject("data"))
			.orElseThrow(() -> error("Could not find data inside payment consent request body"));

		String name = getResourceField(resource, "creditorAccountSweepingName");
		String cpfCnpj = getResourceField(resource, "creditorSweepingCpfCnpj");
		String personType = switch (cpfCnpj.length()) {
			case 11 -> "PESSOA_NATURAL";
			case 14 -> "PESSOA_JURIDICA";
			default -> throw error("The value in creditorSweepingCpfCnpj should be either a CPF or a CNPJ",
				args("creditorSweepingCpfCnpj", cpfCnpj));
		};

		JsonObject creditor = new JsonObjectBuilder()
			.addField("name", name)
			.addField("cpfCnpj", cpfCnpj)
			.addField("personType", personType)
			.build();
		JsonArray creditors = new JsonArray();
		creditors.add(creditor);

		data.add("creditors", creditors);
		logSuccess("Sweeping creditor (same ownership) has been set on the payment consent request body",
			args("payment data", data));

		return env;
	}

	protected String getResourceField(JsonObject resource, String fieldName) {
		return Optional.ofNullable(resource.get(fieldName))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error(String.format("Could not find %s in the resource", fieldName), args("resource", resource)));
	}
}
