package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class CopyBrazilCpfToLoggedUserIdentification extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {

		String alreadySet = env.getString("config", "resource.loggedUserIdentification");
		if (!Strings.isNullOrEmpty(alreadySet)) {
			logSuccess("The logged user identification was already configured and was left unchanged",
				args("loggedUserIdentification", alreadySet));
			return env;
		}

		String cpf = env.getString("config", "resource.brazilCpf");
		if (Strings.isNullOrEmpty(cpf)) {
			throw error("A CPF is needed to identify the logged user of the payment consent, but the 'CPF' field " +
				"in the 'Resource' section of the test configuration is empty");
		}

		env.putString("config", "resource.loggedUserIdentification", cpf);

		logSuccess("Set the logged user identification from the configured CPF",
			args("loggedUserIdentification", cpf));

		return env;
	}
}
