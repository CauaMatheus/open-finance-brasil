package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EditPatchPaymentsRequestToSetDifferentCpf extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject request = Optional.ofNullable(env.getElementFromObject("resource", "brazilPatchPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error("Could not find resource.brazilPatchPixPayment in the environment"));
		JsonObject document = Optional.ofNullable(request.getAsJsonObject("data"))
			.map(data -> data.getAsJsonObject("cancellation"))
			.map(cancellation -> cancellation.getAsJsonObject("cancelledBy"))
			.map(cancelledBy -> cancelledBy.getAsJsonObject("document"))
			.orElseThrow(() -> error("Could not find document object in request body", args("body", request)));

		String currentCpf = Optional.ofNullable(document.get("identification"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Could not find identification field in document object", args("document", document)));

		String newCpf = DictHomologKeys.PROXY_EMAIL_CPF.equals(currentCpf) ? DictHomologKeys.PROXY_PHONE_NUMBER_CPF : DictHomologKeys.PROXY_EMAIL_CPF;
		document.addProperty("identification", newCpf);
		logSuccess("PATCH payments request body has been updated to have a different CPF", args("body", request, "old CPF", currentCpf));

		return env;
	}
}
