package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class CleanBrazilIds extends AbstractCondition {

	private static final String CPF_REGEX = "^\\d{11}$";
	private static final String CNPJ_REGEX = "^[0-9A-Z]{12}[0-9]{2}$";

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate (Environment env) {

		Optional.ofNullable(env.getString("config", "resource.brazilCpf")).ifPresent(brazilCpf -> {
			brazilCpf = cleanId(brazilCpf, "CPF", "^[0-9]+$");
			validateId(brazilCpf, "CPF", CPF_REGEX, "11 digits");
			env.putString("config", "resource.brazilCpf", brazilCpf);
			logSuccess("brazilCpf is valid.", args("brazilCpf", brazilCpf));
		});

		Optional.ofNullable(env.getString("config", "resource.brazilCnpj")).ifPresent(brazilCnpj -> {
			if (!brazilCnpj.matches(CNPJ_REGEX)) {
				throw error("The CNPJ in the test configuration (brazilCnpj) must be exactly 14 characters: the first 12 can be digits or uppercase letters and the last 2 must be digits, with no separators such as '.', '/' or '-' (for example 12345678000190 or H2JWH2WZ4N4P84). The test module cannot continue until the brazilCnpj value is fixed.", args("brazilCnpj", brazilCnpj));
			}
			logSuccess("brazilCnpj is valid.", args("brazilCnpj", brazilCnpj));
		});

		return env;
	}

	private String cleanId(String id, String idType, String allowedCharactersRegex) {
		// Remove allowed special characters.
		String cleanedId = id.replaceAll("[./-]", "");

		// Check for any other special characters
		if (!cleanedId.matches(allowedCharactersRegex)) {
			throw error("The " + idType + " field has special characters different from '.' or '-', meaning the test module cannot continue.");
		}

		return cleanedId;
	}

	private void validateId(String id, String idType, String regex, String requiredDigits) {
		if (!id.matches(regex)) {
			throw error("The " + idType + " field is not in a compliant format (should contain " + requiredDigits + "), meaning the test module cannot continue.");
		}
	}
}
