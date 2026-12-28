package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureTransactionsMoreThanOne extends AbstractCondition {

	public static final String TRANSACTIONS_ENV_KEY = "transactions";

	@Override
	@PreEnvironment(required = TRANSACTIONS_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject transactionsWrapper = env.getObject(TRANSACTIONS_ENV_KEY);
		JsonArray transactions = transactionsWrapper.getAsJsonArray(TRANSACTIONS_ENV_KEY);

		if(transactions.size() <= 1){
			throw error("More than one transaction with paymentType == A_PRAZO were expected");
		}

		logSuccess("More than one transaction with paymentType == A_PRAZO were found");
		return env;
	}
}

