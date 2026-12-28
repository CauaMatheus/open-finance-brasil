package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * Fails unless at least one alphanumeric CNPJ was counted at the given JSONPath by
 * {@link CountAlphanumericCnpjsAtPath} across all processed responses.
 */
public class EnsureAtLeastOneAlphanumericCnpjFound extends AbstractCondition {

	@Override
	@PreEnvironment(strings = "cnpj_path")
	public Environment evaluate(Environment env) {
		String cnpjPath = env.getString("cnpj_path");
		JsonObject counts = env.getObject(CountAlphanumericCnpjsAtPath.COUNTS_ENV_KEY);
		int total = counts != null && counts.has(cnpjPath) ? OIDFJSON.getInt(counts.get(cnpjPath)) : 0;

		if (total == 0) {
			throw error("No response returned an alphanumeric CNPJ at the given path", args("path", cnpjPath));
		}

		logSuccess("At least one alphanumeric CNPJ was returned", args("path", cnpjPath, "total", total));
		return env;
	}
}