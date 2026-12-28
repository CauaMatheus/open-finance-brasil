package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.LinkedHashMap;
import java.util.Map;

public class EnsureInstallmentGroupWithMultipleParcels extends AbstractCondition {

	@Override
	public Environment evaluate(Environment env) {
		JsonObject transactionsWrapper = env.getObject("transactions");
		JsonArray transactions = transactionsWrapper.getAsJsonArray("transactions");

		Map<String, JsonArray> groups = new LinkedHashMap<>();
		for (int i = 0; i < transactions.size(); i++) {
			JsonObject transaction = transactions.get(i).getAsJsonObject();
			JsonElement paymentType = transaction.get("paymentType");
			if (paymentType == null || paymentType.isJsonNull() || !"A_PRAZO".equals(OIDFJSON.getString(paymentType))) {
				continue;
			}
			String transactionDateTime = OIDFJSON.getString(transaction.get("transactionDateTime"));
			groups.computeIfAbsent(transactionDateTime, k -> new JsonArray()).add(transaction);
		}

		for (JsonArray group : groups.values()) {
			if (group.size() > 1) {
				transactionsWrapper.add("transactions", group);
				env.putString("installmentGroupFound", "true");
				logSuccess("Found an A_PRAZO installment group with multiple parcels sharing the same transactionDateTime", args("parcels", group.size()));
				return env;
			}
		}

		transactionsWrapper.add("transactions", new JsonArray());
		env.putString("installmentGroupFound", "false");
		log("Did not find an A_PRAZO installment group with multiple parcels in this page");
		return env;
	}
}
