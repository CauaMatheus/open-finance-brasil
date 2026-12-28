package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class SetCrossOriginTrueAndTopOriginFromSecondSSAOrigin extends AbstractCondition {

	@Override
	@PreEnvironment(required = "software_statement_assertion")
	public Environment evaluate(Environment env) {

		JsonArray uris = getOriginUris(env)
			.orElseThrow(() -> error("There is no software_origin_uris field inside the SSA"));

		if (uris.size() < 2) {
			throw error("The FVP software statement does not have a second software_origin_uris entry; " +
					"register a second origin on the FVP software statement to run this module",
				args("software_origin_uris", uris));
		}

		String topOrigin = OIDFJSON.getString(uris.get(1));

		env.putBoolean("cross_origin", true);
		env.putString("top_origin", topOrigin);

		logSuccess("Cross Origin enabled with the second software_origin_uris entry as Top Origin",
			args("top_origin", topOrigin));

		return env;
	}

	private Optional<JsonArray> getOriginUris(Environment env) {

		return Optional.ofNullable(env.getObject("software_statement_assertion").get("claims"))
			.map(JsonElement::getAsJsonObject)
			.map(claims -> claims.get("software_origin_uris"))
			.map(JsonElement::getAsJsonArray);
	}
}
