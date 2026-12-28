package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;

public class ModifyPortabilityPayloadCustomerContact extends AbstractCondition {

	private static final String ALTERNATIVE_PHONE = "11988888888";

	@Override
	@PreEnvironment(required = "resource_request_entity_claims")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		JsonObject data = env.getObject("resource_request_entity_claims").getAsJsonObject("data");
		if (data == null || !data.has("customerContact") || !data.get("customerContact").isJsonArray()
			|| data.getAsJsonArray("customerContact").isEmpty()) {
			throw error("Could not find data.customerContact in the portability request claims");
		}

		JsonArray customerContact = data.getAsJsonArray("customerContact");
		JsonObject contact = customerContact.get(0).getAsJsonObject();
		String originalValue = OIDFJSON.getString(contact.get("value"));
		String newValue = ALTERNATIVE_PHONE.equals(originalValue) ? "11977777777" : ALTERNATIVE_PHONE;
		contact.addProperty("value", newValue);

		logSuccess("Changed data.customerContact[0].value so the payload differs from the previous request",
			Map.of("original", originalValue, "new", newValue));
		return env;
	}
}
