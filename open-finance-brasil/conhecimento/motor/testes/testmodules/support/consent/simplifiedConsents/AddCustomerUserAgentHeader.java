package net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class AddCustomerUserAgentHeader extends AbstractCondition {
	@Override
	public Environment evaluate(Environment env) {
		JsonObject headers = env.getObject("resource_endpoint_request_headers");
		if (headers == null) {
			headers = new JsonObject();
		}
		headers.addProperty("x-customer-user-agent", "OBBSB-CS");
		env.putObject("resource_endpoint_request_headers", headers);
		logSuccess("Added dummy customer IP address to resource endpoint request headers", headers);
		return env;
	}
}
