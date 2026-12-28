package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.HashSet;
import java.util.Set;

public class EnsureInstallmentBillForecastDatesDistinct extends AbstractCondition {

	public static final String TRANSACTIONS_ENV_KEY = "transactions";

	@Override
	@PreEnvironment(required = TRANSACTIONS_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject transactionsWrapper = env.getObject(TRANSACTIONS_ENV_KEY);
		JsonArray transactions = transactionsWrapper.getAsJsonArray(TRANSACTIONS_ENV_KEY);

		if (transactions.isEmpty()) {
			throw error("No multi-parcel A_PRAZO installment purchase found across all accounts");
		}

		Set<String> seenDates = new HashSet<>();
		for (int i = 0; i < transactions.size(); i++) {
			JsonObject transaction = transactions.get(i).getAsJsonObject();
			if (!transaction.has("billForecastDate")) {
				throw error("billForecastDate not present on installment transaction");
			}
			String billForecastDate = OIDFJSON.getString(transaction.get("billForecastDate"));
			if (billForecastDate.isBlank()) {
				throw error("billForecastDate is blank on installment transaction");
			}
			if (!seenDates.add(billForecastDate)) {
				throw error("Duplicate billForecastDate '" + billForecastDate + "' found across parcels of the same purchase");
			}
		}

		logSuccess("All " + transactions.size() + " installment parcels have distinct billForecastDate values");
		return env;
	}
}