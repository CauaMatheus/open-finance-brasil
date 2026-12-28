package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ValidateQresConfig;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;
import java.util.Optional;

public class SetTransactionIdentificationFromQresQrCode extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		String txId = env.getString(ValidateQresConfig.QRES_TXID_ENV_KEY);
		if (txId == null || txId.isEmpty()) {
			throw error("QRES TXID was not found in the environment");
		}

		JsonElement paymentData = Optional.ofNullable(env.getElementFromObject("resource", "brazilPixPayment.data"))
			.orElseThrow(() -> error("Could not find brazilPixPayment.data in the resource"));

		setTransactionIdentification(paymentData, txId);
		logSuccess("Set transactionIdentification on the payment request from the QRES qrCode TXID",
			Map.of("transactionIdentification", txId));
		return env;
	}

	private void setTransactionIdentification(JsonElement paymentData, String txId) {
		if (paymentData.isJsonArray()) {
			JsonArray payments = paymentData.getAsJsonArray();
			for (int i = 0; i < payments.size(); i++) {
				payments.get(i).getAsJsonObject().addProperty("transactionIdentification", txId);
			}
		} else {
			paymentData.getAsJsonObject().addProperty("transactionIdentification", txId);
		}
	}
}
