package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;

public class SetProtectedResourceUrlToSelfEndpoint extends AbstractCondition {

	@Override
	@PostEnvironment(strings = "protected_resource_url")
	public Environment evaluate(Environment env) {

		JsonObject body;
		try {
			body = OIDFJSON.toObject(
					BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
						.orElse(env.getObject("resource_endpoint_response"))
				);
		} catch (ParseException e) {
			throw error("Could not parse body");
		}

		JsonObject links = body.getAsJsonObject("links");

		String selfLink = OIDFJSON.getString(links.get("self"));
		String decodedSelfLink = URLDecoder.decode(selfLink, StandardCharsets.UTF_8);
		env.putString("protected_resource_url", decodedSelfLink);

		log(String.format("Hitting the endpoint: %s", decodedSelfLink));
		return env;
	}
}

