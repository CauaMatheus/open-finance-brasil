package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class ModifyPayloadToOldValues extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"resource_request_entity_claims", "old_data"})
	@PostEnvironment(required = {"resource_request_entity_claims"})
	public Environment evaluate(Environment env) {
		JsonObject obj = env.getObject("resource_request_entity_claims");
		obj.addProperty("iat", env.getLong("old_iat"));
		obj.addProperty("jti", env.getString("old_jti"));
		JsonObject oldData = env.getObject("old_data");
		obj.add("data", oldData);
		return env;
	}

}
