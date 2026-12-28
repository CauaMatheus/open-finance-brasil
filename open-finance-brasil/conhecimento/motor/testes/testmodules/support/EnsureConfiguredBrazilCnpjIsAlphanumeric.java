package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureConfiguredBrazilCnpjIsAlphanumeric extends AbstractCondition {

	private static final String EXPECTED_FORMAT = "This test requires an alphanumeric CNPJ: 12 characters that are digits or "
		+ "uppercase letters, with at least one letter, followed by 2 numeric check digits, with no separators such as "
		+ "'.', '/' or '-' (for example 5W685362006744). A CNPJ made of numbers only is not accepted.";

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String cnpj = env.getString("config", "resource.brazilCnpj");

		if (Strings.isNullOrEmpty(cnpj)) {
			throw error("The 'brazilCnpj' field is missing from the 'Resource' section in the test configuration. " + EXPECTED_FORMAT);
		}

		if (!EnsureCnpjIsAlphanumeric.ALPHANUMERIC_CNPJ.matcher(cnpj).matches()) {
			throw error("The 'brazilCnpj' field in the 'Resource' section in the test configuration is not an alphanumeric CNPJ. "
				+ EXPECTED_FORMAT, args("brazilCnpj", cnpj));
		}

		logSuccess("The 'brazilCnpj' field in the test configuration is an alphanumeric CNPJ", args("brazilCnpj", cnpj));
		return env;
	}
}
