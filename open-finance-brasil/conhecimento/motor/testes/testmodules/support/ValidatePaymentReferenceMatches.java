package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.jsonAsserting.AbstractJsonAssertingCondition;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class ValidatePaymentReferenceMatches extends AbstractJsonAssertingCondition {
	@Override
	@PreEnvironment(required = {"resource_request_entity_claims","resource_endpoint_response_full"})
	public Environment evaluate(Environment environment) {
		JsonObject request = environment.getObject("resource_request_entity_claims");
		JsonElement response = bodyFrom(environment,"resource_endpoint_response_full");

		String requestedPaymentRef = OIDFJSON.getString(Optional.ofNullable(request.get("data").getAsJsonObject().get("paymentReference"))
			.orElseThrow(() -> error("No paymentReference found inside request.")) );
		String responsePaymentRef = OIDFJSON.getString(Optional.ofNullable(response.getAsJsonObject().get("data").getAsJsonObject().get("paymentReference"))
			.orElseThrow(() -> error("No paymentReference found inside response.")) );

		if(!requestedPaymentRef.equals(responsePaymentRef)){
			throw error("Response returned paymentReference doesn't match value from request", args("request", requestedPaymentRef, "response", responsePaymentRef));
		}
		logSuccess("Response paymentReference matches request");

		return environment;
	}

}

