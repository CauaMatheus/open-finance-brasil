package net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

/**
 * Sets the client scope to only include openid and consent:{consentId}.
 * This removes all other scopes like accounts, resources, nrp-consents, payments, etc.
 */
public class SetClientScopeToOnlyConsentId extends AbstractCondition {

	@Override
	@PreEnvironment(required = "client", strings = "consent_id")
	@PostEnvironment(required = "client")
	public Environment evaluate(Environment env) {
		String consentId = env.getString("consent_id");

		JsonObject client = env.getObject("client");

		String scope = "openid consent:" + consentId;

		client.addProperty("scope", scope);

		logSuccess("Set client's scope to only '" + scope + "'", client);

		return env;
	}
}

