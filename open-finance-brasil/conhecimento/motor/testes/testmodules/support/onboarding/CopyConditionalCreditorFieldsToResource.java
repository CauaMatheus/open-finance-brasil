package net.openid.conformance.openbanking_brasil.testmodules.support.onboarding;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CopyConditionalCreditorFieldsToResource extends AbstractCondition {

	private static final List<String> CREDITOR_FIELDS = List.of(
		"creditorAccountIspb",
		"creditorAccountIssuer",
		"creditorAccountNumber",
		"creditorAccountAccountType",
		"creditorName",
		"creditorCpfCnpj"
	);

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		Map<String, String> values = new LinkedHashMap<>();
		List<String> missing = new ArrayList<>();
		for (String field : CREDITOR_FIELDS) {
			String value = env.getString("config", "conditionalResources." + field);
			if (Strings.isNullOrEmpty(value)) {
				missing.add("conditionalResources." + field);
			} else {
				values.put(field, value);
			}
		}
		if (!missing.isEmpty()) {
			throw error("The creditor fields are required to create a payment consent when the consents API is not registered",
				args("missing", missing));
		}

		values.forEach((field, value) -> env.putString("config", "resource." + field, value));
		logSuccess("Copied the creditor fields to the payment consent resource", args("creditor", values));
		return env;
	}
}
