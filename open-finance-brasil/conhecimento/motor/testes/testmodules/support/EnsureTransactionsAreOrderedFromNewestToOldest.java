package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;

public class EnsureTransactionsAreOrderedFromNewestToOldest extends AbstractCondition {

	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
		JsonObject body = JsonParser.parseString(env.getString("resource_endpoint_response_full", "body"))
			.getAsJsonObject();

		JsonArray dataArray = body.getAsJsonArray("data");

		if (dataArray == null || dataArray.size() <= 1) {
			logSuccess("Transaction list has 0 or 1 elements, ordering is trivially correct");
			return env;
		}

		LocalDateTime previousDateTime = null;

		for (int i = 0; i < dataArray.size(); i++) {
			JsonObject transaction = dataArray.get(i).getAsJsonObject();
			String dateTimeString = OIDFJSON.getString(transaction.get("transactionDateTime"));

			try {
				LocalDateTime currentDateTime = LocalDateTime.parse(dateTimeString, FORMATTER);

				if (previousDateTime != null && currentDateTime.isAfter(previousDateTime)) {
					throw error("Transactions are not ordered from newest to oldest",
						Map.of(
							"index", i,
							"previousDateTime", previousDateTime.toString(),
							"currentDateTime", currentDateTime.toString()
						));
				}

				previousDateTime = currentDateTime;
			} catch (DateTimeParseException e) {
				throw error("Could not parse transactionDateTime", e,
					Map.of("transactionDateTime", dateTimeString, "index", i));
			}
		}

		logSuccess("All transactions are correctly ordered from newest to oldest");
		return env;
	}
}
