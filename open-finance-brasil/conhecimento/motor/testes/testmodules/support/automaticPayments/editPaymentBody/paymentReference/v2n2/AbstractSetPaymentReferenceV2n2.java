package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.AbstractSetPaymentReference;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public abstract class AbstractSetPaymentReferenceV2n2 extends AbstractSetPaymentReference {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data in payments payload"));

		JsonObject recurringConfig = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.map(JsonElement::getAsJsonObject)
			.map(body -> body.getAsJsonObject("data"))
			.map(body -> body.getAsJsonObject("recurringConfiguration"))
			.map(config -> config.getAsJsonObject("automatic"))
			.orElseThrow(() -> error("Unable to find recurring configuration in payments consent payload"));

		String referenceStartDate = Optional.ofNullable(recurringConfig.get("referenceStartDate"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find referenceStartDate inside payments payload"));
		data.addProperty("paymentReference", getPaymentReference(
			manipulateDate(referenceStartDate)));

		logSuccess("The paymentReference field has been set in the recurring payments request body",
			args("data", data));

		return env;
	}

	protected String manipulateDate(String dateStr) {
		return dateStr;
	}
}
