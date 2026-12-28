package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.regex.Pattern;

/**
 * Counts the values at the given JSONPath that match the alphanumeric CNPJ pattern,
 * accumulating the total per path across responses. Never fails — absent fields and
 * non-matching values (e.g. CPFs or legacy numeric CNPJs) simply do not count.
 * Pair with {@link EnsureAtLeastOneAlphanumericCnpjFound} once all responses have
 * been processed.
 */
public class CountAlphanumericCnpjsAtPath extends AbstractCondition {
	private static final Pattern ALPHANUMERIC_CNPJ = Pattern.compile("^(?=[0-9A-Z]*[A-Z])[0-9A-Z]{12}[0-9]{2}$");

	public static final String COUNTS_ENV_KEY = "alphanumeric_cnpj_counts";

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full", strings = "cnpj_path")
	@PostEnvironment(required = "alphanumeric_cnpj_counts")
	public Environment evaluate(Environment env) {
		JsonObject response = env.getObject("resource_endpoint_response_full");
		String bodyStr = OIDFJSON.getString(response.get("body"));
		String cnpjPath = env.getString("cnpj_path");
		JsonElement body = JsonParser.parseString(bodyStr);

		int matches = 0;
		try {
			JsonElement result = JsonPath.read(body, cnpjPath);
			if (result.isJsonArray()) {
				for (JsonElement el : result.getAsJsonArray()) {
					if (el.isJsonPrimitive() && ALPHANUMERIC_CNPJ.matcher(OIDFJSON.getString(el)).matches()) {
						matches++;
					}
				}
			} else if (result.isJsonPrimitive() && ALPHANUMERIC_CNPJ.matcher(OIDFJSON.getString(result)).matches()) {
				matches++;
			}
		} catch (PathNotFoundException e) {
			// field absent in this response — nothing to count
		}

		JsonObject counts = env.getObject(COUNTS_ENV_KEY);
		if (counts == null) {
			counts = new JsonObject();
			env.putObject(COUNTS_ENV_KEY, counts);
		}
		int total = counts.has(cnpjPath) ? OIDFJSON.getInt(counts.get(cnpjPath)) + matches : matches;
		counts.addProperty(cnpjPath, total);

		log("Counted alphanumeric CNPJs at path", args("path", cnpjPath, "matches_in_response", matches, "total_so_far", total));
		return env;
	}
}