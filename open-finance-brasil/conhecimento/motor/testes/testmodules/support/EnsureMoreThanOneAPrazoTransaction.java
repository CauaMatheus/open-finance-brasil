package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureMoreThanOneAPrazoTransaction extends AbstractCondition {
	public static final String TRANSACTIONS_ENV_KEY = "transactions";

	@Override
	@PreEnvironment(required = TRANSACTIONS_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject transactionsWrapper = env.getObject(TRANSACTIONS_ENV_KEY);
		JsonArray transactions = transactionsWrapper.getAsJsonArray(TRANSACTIONS_ENV_KEY);

		JsonArray aPrazoTransactions = new JsonArray();
		for (int i = 0; i < transactions.size(); i++) {
			JsonElement paymentType = OIDFJSON.toObject(transactions.get(i)).get("paymentType");
			if (paymentType != null && !paymentType.isJsonNull() && "A_PRAZO".equals(OIDFJSON.getString(paymentType))) {
				aPrazoTransactions.add(transactions.get(i));
			}
		}

		transactionsWrapper.add(TRANSACTIONS_ENV_KEY, aPrazoTransactions);

		if(aPrazoTransactions.size() > 1){
			env.putString("APrazoTransactionPresent", String.valueOf(true));
			logSuccess("Found more than one A_PRAZO transaction in this page", args("count", aPrazoTransactions.size()));
		} else {
			env.putString("APrazoTransactionPresent", String.valueOf(false));
			log("Did not find more than one A_PRAZO transaction in this page");
		}

		return env;
	}
}