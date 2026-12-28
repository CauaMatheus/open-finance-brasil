package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class StorePaymentIdsInEnvironment extends AbstractCondition {

	@Override
	@PreEnvironment(required = "payment_ids")
	@PostEnvironment(strings = {"payment_id1", "payment_id2"})
	public Environment evaluate(Environment env) {
		JsonObject paymentIdsObject = env.getObject("payment_ids");

		if (!paymentIdsObject.has("paymentIds")) {
			throw error("Missing 'paymentIds' array in payment_ids object");
		}

		JsonElement paymentIdsElement = paymentIdsObject.get("paymentIds");

		if (paymentIdsElement == null || paymentIdsElement instanceof JsonNull) {
			throw error("'paymentIds' is null in payment_ids object");
		}

		if (!paymentIdsElement.isJsonArray()) {
			throw error("'paymentIds' is not a JSON array");
		}

		JsonArray paymentIds = paymentIdsElement.getAsJsonArray();

		if (paymentIds.size() < 2) {
			throw error("Expected at least 2 payment IDs, but found " + paymentIds.size());
		}

		String paymentId1 = OIDFJSON.getString(paymentIds.get(0));
		String paymentId2 = OIDFJSON.getString(paymentIds.get(1));

		env.putString("payment_id1", paymentId1);
		env.putString("payment_id2", paymentId2);

		logSuccess("Stored payment IDs in environment",
			args("payment_id1", paymentId1, "payment_id2", paymentId2));

		return env;
	}
}
