package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import static java.util.Optional.ofNullable;
import static java.util.stream.StreamSupport.stream;

public class EnsureTopOriginIsRegisteredAndDiffersFromOrigin extends AbstractCondition {

	private static final String ENV_TOP_ORIGIN = "top_origin";
	private static final String ENV_SOFTWARE_ORIGIN_URI = "software_origin_uri";

	private static final String MIDDING_SSA_SOFTWARE_ORIGIN_URIS =
		"There is no software_origin_uris field inside the SSA";

	@Override
	@PreEnvironment(required = "software_statement_assertion", strings = {ENV_SOFTWARE_ORIGIN_URI, ENV_TOP_ORIGIN})
	public Environment evaluate(Environment env) {

		String origin = env.getString(ENV_SOFTWARE_ORIGIN_URI);
		String topOrigin = env.getString(ENV_TOP_ORIGIN);

		if (topOrigin.equals(origin)) {
			throw error("Top Origin must differ from Origin (the first software_origin_uris entry)",
				args("origin", origin, ENV_TOP_ORIGIN, topOrigin));
		}

		JsonArray softwareStatementUris = getSSAUris(env);

		if (!isTopOriginRegistered(topOrigin, softwareStatementUris)) {
			throw error("Top Origin is not present in the SSA's software_origin_uris",
				args(ENV_TOP_ORIGIN, topOrigin, "software_origin_uris", softwareStatementUris));
		}

		logSuccess("Top Origin is present in software_origin_uris and differs from Origin",
			args("origin", origin, ENV_TOP_ORIGIN, topOrigin));

		return env;
	}

	private boolean isTopOriginRegistered(
		String topOrigin, JsonArray softwareStatementUris) {

		return stream(softwareStatementUris.spliterator(), false)
			.map(OIDFJSON::getString)
			.anyMatch(topOrigin::equals);
	}

	private JsonArray getSSAUris(Environment env) {

		return ofNullable(env.getObject("software_statement_assertion").get("claims"))
			.map(JsonElement::getAsJsonObject)
			.map(claims -> claims.get("software_origin_uris"))
			.map(JsonElement::getAsJsonArray)
			.orElseThrow(() -> error(MIDDING_SSA_SOFTWARE_ORIGIN_URIS));
	}
}
