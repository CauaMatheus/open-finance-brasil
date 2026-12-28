package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class ExtractDueInstalments extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = "dueInstalments")
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);

			if (!body.has("data") || !body.getAsJsonObject("data").has("dueInstalments")) {
				throw error("Missing 'data.dueInstalments' field in response body", args("body", body));
			}

			int value = OIDFJSON.getInt(body.getAsJsonObject("data").get("dueInstalments"));
			env.putString("dueInstalments", String.valueOf(value));

			logSuccess("Extracted dueInstalments count from body", args("dueInstalments", value));
			return env;

		} catch (ParseException e) {
			throw error("Could not parse response body", e);
		}
	}
}

