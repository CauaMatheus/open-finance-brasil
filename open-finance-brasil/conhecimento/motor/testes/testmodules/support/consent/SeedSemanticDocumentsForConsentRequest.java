package net.openid.conformance.openbanking_brasil.testmodules.support.consent;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.testmodule.Environment;

public class SeedSemanticDocumentsForConsentRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String cpf = env.getString("config", "resource.brazilCpf");
		String cnpj = env.getString("config", "resource.brazilCnpj");

		if (Strings.isNullOrEmpty(cpf)) {
			throw error("The 'brazilCpf' field is missing from the 'Resource' section in the test configuration. "
				+ "Every consent carries a loggedUser document, so fill in the CPF of a customer of the institution.");
		}

		env.putString(SemanticType.CPF.envKey(), cpf);
		if (Strings.isNullOrEmpty(cnpj)) {
			env.removeNativeValue(SemanticType.CNPJ.envKey());
		} else {
			env.putString(SemanticType.CNPJ.envKey(), cnpj);
		}

		logSuccess("Seeded the consent request documents from the test configuration",
			args("cpf", cpf, "cnpj", cnpj));
		return env;
	}
}
