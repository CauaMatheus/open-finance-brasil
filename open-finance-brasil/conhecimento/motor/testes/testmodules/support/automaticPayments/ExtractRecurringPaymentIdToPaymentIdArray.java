package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JsonObjectBuilder;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExtractRecurringPaymentIdToPaymentIdArray extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	@PostEnvironment(required = "recurringPaymentIds")
	public Environment evaluate(Environment env) {
		JsonObject response = extractResponseFromEnv(env);
		List<String> recurringPaymentIdsFromResponse = extractRecurringPaymentIdsFromResponse(response);
		JsonObject recurringPaymentIds = extractRecurringPaymentIdsObjectFromEnv(env);
		JsonArray recurringPaymentIdsArray = recurringPaymentIds.getAsJsonArray("recurringPaymentIdsArray");

		recurringPaymentIdsFromResponse.forEach(recurringPaymentIdsArray::add);
		env.putObject("recurringPaymentIds", recurringPaymentIds);
		logSuccess("The recurringPaymentId(s) has been extracted from the payment and added to the array",
			args("recurringPaymentIds", recurringPaymentIdsArray));

		return env;
	}

	private JsonObject extractResponseFromEnv(Environment env) {
		try {
			return BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.map(JsonElement::getAsJsonObject)
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
	}

	private List<String> extractRecurringPaymentIdsFromResponse(JsonObject response) {
		JsonElement dataElement = response.get("data");
		if (dataElement == null) {
			throw error("Could not find data in the response", args("response", response));
		}
		List<String> ids = new ArrayList<>();

		if (dataElement.isJsonObject()) {
			String recurringPaymentId = OIDFJSON.getString(Optional.ofNullable(dataElement.getAsJsonObject().get("recurringPaymentId"))
				.orElseThrow(() -> error("Could not find recurringPaymentId in the response object", args("element", dataElement.getAsJsonObject())) ));
			ids.add(recurringPaymentId);

		} else if (dataElement.isJsonArray()) {
			JsonArray dataArray = dataElement.getAsJsonArray();
			for (JsonElement element : dataArray) {
				String recurringPaymentId = OIDFJSON.getString(Optional.ofNullable(element.getAsJsonObject().get("recurringPaymentId"))
					.orElseThrow(() -> error("Could not find recurringPaymentId in the response array element", args("element", element.getAsJsonObject())) ));
				ids.add(recurringPaymentId);
			}
		}

		return ids;
	}

	private JsonObject extractRecurringPaymentIdsObjectFromEnv(Environment env) {
		return Optional.ofNullable(env.getObject("recurringPaymentIds"))
			.orElse(createNewRecurringPaymentIdsObject());
	}

	private JsonObject createNewRecurringPaymentIdsObject() {
		JsonArray recurringPaymentIdsArray = new JsonArray();
		return new JsonObjectBuilder().addField("recurringPaymentIdsArray", recurringPaymentIdsArray).build();
	}
}
