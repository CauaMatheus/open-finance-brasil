package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class AddJourneyObjectToConsentRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "consent_endpoint_request" )
	@PostEnvironment(required = "consent_endpoint_request")
	public Environment evaluate(Environment env) {

		JsonObject consentRequest = env.getObject("consent_endpoint_request");
		JsonObject data = consentRequest.getAsJsonObject("data");

		JsonObject journey = new JsonObject();
		journey.addProperty("isLinked", true);
		journey.addProperty("linkId", env.getString("consent_id"));

		data.add("journey", journey);

		logSuccess("Added isLinked to consent request", args("consent_endpoint_request", consentRequest));

		return env;
	}
}
