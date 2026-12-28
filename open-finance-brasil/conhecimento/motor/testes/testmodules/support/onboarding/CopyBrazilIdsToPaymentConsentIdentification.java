package net.openid.conformance.openbanking_brasil.testmodules.support.onboarding;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CopyBrazilIdsToPaymentConsentIdentification extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String cpf = env.getString("config", "resource.brazilCpf");
		if (Strings.isNullOrEmpty(cpf)) {
			throw error("brazilCpf is required to create a payment consent");
		}
		env.putString("config", "resource.loggedUserIdentification", cpf);

		String cnpj = env.getString("config", "resource.brazilCnpj");
		if (!Strings.isNullOrEmpty(cnpj)) {
			env.putString("config", "resource.businessEntityIdentification", cnpj);
		}

		logSuccess("Copied brazilCpf and brazilCnpj to the payment consent identification fields",
			args("loggedUserIdentification", cpf, "businessEntityIdentification", cnpj));
		return env;
	}
}
