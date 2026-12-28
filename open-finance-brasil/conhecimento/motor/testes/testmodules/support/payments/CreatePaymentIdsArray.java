package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonArray;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CreatePaymentIdsArray extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {"payment_id1", "payment_id2"})
	@PostEnvironment(required = "payment_ids")
	public Environment evaluate(Environment env) {
		String paymentId1 = env.getString("payment_id1");
		String paymentId2 = env.getString("payment_id2");

		if (paymentId1 == null || paymentId1.isEmpty()) {
			throw error("Missing 'payment_id1' in environment");
		}

		if (paymentId2 == null || paymentId2.isEmpty()) {
			throw error("Missing 'payment_id2' in environment");
		}

		JsonArray paymentIds = new JsonArray();
		paymentIds.add(paymentId1);
		paymentIds.add(paymentId2);

		com.google.gson.JsonObject paymentIdsObject = new com.google.gson.JsonObject();
		paymentIdsObject.add("paymentIds", paymentIds);

		env.putObject("payment_ids", paymentIdsObject);

		logSuccess("Extracted payment IDs from environment into payment_ids array",
			args("payment_id1", paymentId1, "payment_id2", paymentId2, "payment_ids", paymentIds));

		return env;
	}
}
