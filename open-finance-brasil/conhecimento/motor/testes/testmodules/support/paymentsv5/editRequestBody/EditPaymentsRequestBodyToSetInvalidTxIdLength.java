package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EditPaymentsRequestBodyToSetInvalidTxIdLength extends AbstractCondition {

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
				editTransactionIdentification(payment);
			}
		} else if (dataElement.isJsonObject()) {
			JsonObject data = dataElement.getAsJsonObject();
			editTransactionIdentification(data);
		} else {
			throw error("Payment is not of a valid type", args("payment data", dataElement));
		}

		logSuccess("Successfully edited request body to update field",
			args("field", "transactionIdentification", "request body", env.getObject("resource_request_entity_claims")));

		return env;
	}

	private void editTransactionIdentification(JsonObject payment) {
		String localInstrument = OIDFJSON.getString(payment.get("localInstrument"));
		int targetSize;
		switch (localInstrument) {
			case "QRES":
			case "APES":
				targetSize = 26;
				break;
			case "QRDN":
			case "APDN":
				targetSize = 25;
				break;
			default:
				throw error("This condition applies to QR code tests",
					args("localInstrument", localInstrument, "expected", "QRES, APES, QRDN, or APDN"));
		}

		String txId = OIDFJSON.getString(payment.get("transactionIdentification"));
		int originalSize = txId.length();
		int sizeDiff = targetSize - originalSize;

		if (sizeDiff < 0) {
			txId = txId.substring(0, targetSize);
		} else if (sizeDiff > 0) {
			txId = txId + txId.substring(0, sizeDiff);
		}

		payment.addProperty("transactionIdentification", txId);
	}
}
