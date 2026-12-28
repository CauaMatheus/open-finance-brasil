package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class EnsureTransactionBillForecastDateNextMonth extends AbstractCondition {
	public static final String TRANSACTIONS_ENV_KEY = "transactions";

	private static final DateTimeFormatter YEAR_MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");
	private static final Pattern BILL_FORECAST_DATE_PATTERN = Pattern.compile("^\\d{4}-(0[1-9]|1[0-2])$");

	@Override
	@PreEnvironment(required = TRANSACTIONS_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject transactionsWrapper = env.getObject(TRANSACTIONS_ENV_KEY);
		JsonArray transactions = transactionsWrapper.getAsJsonArray(TRANSACTIONS_ENV_KEY);

		Map<String, List<JsonObject>> groupsByTransactionDateTime = new LinkedHashMap<>();
		for (int i = 0; i < transactions.size(); i++) {
			JsonObject transaction = transactions.get(i).getAsJsonObject();
			if (!transaction.has("transactionDateTime")) {
				throw error("transactionDateTime not present in transaction", args("transactionIndex", i));
			}
			String transactionDateTime = OIDFJSON.getString(transaction.get("transactionDateTime"));
			groupsByTransactionDateTime
				.computeIfAbsent(transactionDateTime, k -> new ArrayList<>())
				.add(transaction);
		}

		boolean foundCorrelatedGroup = false;
		for (Map.Entry<String, List<JsonObject>> group : groupsByTransactionDateTime.entrySet()) {
			if (group.getValue().size() > 1) {
				foundCorrelatedGroup = true;
				validateCorrelatedGroup(group.getKey(), group.getValue());
			}
		}

		if (!foundCorrelatedGroup) {
			throw error("No correlated installment group (more than one A_PRAZO parcel sharing the same transactionDateTime) was found");
		}

		logSuccess("At least one installment group has more than one correlated parcel (same transactionDateTime), and each such group's billForecastDate values form a consecutive range of months");
		return env;
	}

	private void validateCorrelatedGroup(String transactionDateTime, List<JsonObject> parcels) {
		List<YearMonth> months = new ArrayList<>(parcels.size());
		for (JsonObject parcel : parcels) {
			if (!parcel.has("billForecastDate")) {
				throw error("billForecastDate not present", args("transactionDateTime", transactionDateTime));
			}
			String billForecastDateStr = OIDFJSON.getString(parcel.get("billForecastDate"));
			if (!BILL_FORECAST_DATE_PATTERN.matcher(billForecastDateStr).matches()) {
				throw error("billForecastDate does not match the expected yyyy-MM pattern",
					args("transactionDateTime", transactionDateTime, "billForecastDate", billForecastDateStr));
			}
			months.add(YearMonth.parse(billForecastDateStr, YEAR_MONTH_FORMATTER));
		}

		months.sort(null);
		for (int i = 1; i < months.size(); i++) {
			if (!months.get(i - 1).plusMonths(1).equals(months.get(i))) {
				throw error("billForecastDate values do not form a consecutive range of months",
					args(
						"transactionDateTime", transactionDateTime,
						"parcels", parcels.size(),
						"earliest", months.get(0).toString(),
						"latest", months.get(months.size() - 1).toString()
					));
			}
		}
	}
}
