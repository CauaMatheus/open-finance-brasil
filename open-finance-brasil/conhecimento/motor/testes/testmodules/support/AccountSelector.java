package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class AccountSelector extends AbstractCondition {

	@Override
	@PostEnvironment(strings = "accountId")
	@PreEnvironment(required = "resource_endpoint_response_full")
	public Environment evaluate(Environment env) {
	try {
		JsonObject body = OIDFJSON.toObject(
			BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
				.orElseThrow(() -> error("Could not extract body from response"))
		);


		JsonArray dataArray = Optional.ofNullable(body.get("data")).orElse(new JsonArray()).getAsJsonArray();
		if(dataArray.isEmpty()) {
			throw error("Data field is empty, no further processing required.");
		}

		String accountID = OIDFJSON.getString(dataArray.get(0).getAsJsonObject().get("accountId"));
		env.putString("accountId", accountID);
		logSuccess("Specific account selected",args("Account ID",accountID));
		return env;
	} catch (ParseException e) {
		throw error("Could not parse body");
	}
}

}
