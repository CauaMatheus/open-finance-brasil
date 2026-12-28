package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EditRecurringPaymentsBodyToAddProxyFieldAsCreditorCpfCnpj extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data in payments payload"));

		String cpfCnpj = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.map(consentData -> consentData.getAsJsonArray("creditors"))
			.filter(array -> !array.isEmpty())
			.map(array -> array.get(0).getAsJsonObject())
			.map(creditor -> creditor.get("cpfCnpj"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find creditor CPF/CNPJ in resource"));

		data.addProperty("proxy", cpfCnpj);

		logSuccess("The proxy field has been added to the payload with value matching creditor CPF/CNPJ",
			args("data", data));

		return env;
	}

}
