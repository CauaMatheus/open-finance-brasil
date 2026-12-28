package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EditPaymentsRequestBodyToReplaceLocalInstrumentForNonNfcVersion extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		JsonElement dataElement = Optional.ofNullable(
			env.getElementFromObject("resource_request_entity_claims", "data")
		).orElseThrow(() -> error("Could not find data inside the body"));

		if (dataElement.isJsonArray()) {
			JsonArray data = dataElement.getAsJsonArray();
			for (JsonElement paymentElement : data) {
				JsonObject payment = paymentElement.getAsJsonObject();
				editLocalInstrument(payment);
			}
		} else if (dataElement.isJsonObject()) {
			JsonObject data = dataElement.getAsJsonObject();
			editLocalInstrument(data);
		} else {
			throw error("Payment is not of a valid type", args("payment data", dataElement));
		}

		logSuccess("Successfully edited request body to update field",
			args("field", "localInstrument", "request body", env.getObject("resource_request_entity_claims")));

		return env;
	}

	private void editLocalInstrument(JsonObject payment) {
		String localInstrument = OIDFJSON.getString(payment.get("localInstrument"));
		localInstrument = "QR" + localInstrument.substring(2, 4);
		payment.addProperty("localInstrument", localInstrument);
	}
}
