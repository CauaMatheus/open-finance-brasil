package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;

public class ExtractTimeSensitiveFieldsFromPayload extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_request_entity_claims")
	@PostEnvironment(required = {"resource_request_entity_claims", "old_data"})
	public Environment evaluate(Environment env) {
		JsonObject obj = env.getObject("resource_request_entity_claims");
		Long iat = OIDFJSON.getLong(obj.get("iat"));
		env.putLong("old_iat", iat);
		logSuccess("Extracted 'iat' from resource_request_entity_claims", Map.of("iat", iat));
		String jti = OIDFJSON.getString(obj.get("jti"));
		env.putString("old_jti", jti);
		logSuccess("Extracted 'jti' from resource_request_entity_claims", Map.of("jti", jti));
		obj = obj.getAsJsonObject("data");
		env.putObject("old_data", obj);
		return env;
	}

}
